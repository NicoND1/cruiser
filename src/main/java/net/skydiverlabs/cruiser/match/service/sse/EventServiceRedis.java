package net.skydiverlabs.cruiser.match.service.sse;

import io.lettuce.core.Range;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import io.lettuce.core.pubsub.RedisPubSubAdapter;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import io.lettuce.core.pubsub.api.sync.RedisPubSubCommands;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.match.controller.SSEQueueEvent;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class EventServiceRedis implements EventService {
    private final StatefulRedisConnection<String, String> redis;
    private final StatefulRedisPubSubConnection<String, String> redisPubSub;
    private final SSEEventMapper eventMapper;

    private final Pattern channelPattern;
    private BiConsumer<UUID, SSEQueueEvent<?>> pubSubMessageHandler;

    @Inject
    public EventServiceRedis(StatefulRedisConnection<String, String> redis, StatefulRedisPubSubConnection<String, String> redisPubSub, SSEEventMapper eventMapper) {
        this.redis = redis;
        this.redisPubSub = redisPubSub;
        this.eventMapper = eventMapper;

        this.channelPattern = Pattern.compile("queue:player:(?<playerId>[^:]+):event");
    }

    private @NotNull String redisKey(@NotNull UUID playerId) {
        return "queue:player:" + playerId + ":event";
    }

    private @NotNull String redisChannelKey() {
        return "queue:player:*:event";
    }

    @Override
    public <T> void addEvent(@NotNull UUID playerId, @NotNull SSEQueueEvent<T> event, boolean sendPubSub) {
        RedisCommands<String, String> redisSync = this.redis.sync();

        String value = this.eventMapper.serialize(event);
        redisSync.multi();
        redisSync.zincrby(redisKey(playerId), 1.0D, value);
        redisSync.expire(redisKey(playerId), 60);
        if (sendPubSub) {
            redisSync.publish(redisKey(playerId), value);
        }
        redisSync.exec();
    }

    @Override
    public List<SSEQueueEvent<Object>> find(@NotNull UUID playerId, @NotNull String lastId) {
        // TODO: use lastId for range lower bound
        List<String> rawEvents = this.redis.sync().zrangebyscore(redisKey(playerId), Range.create(1, Integer.MAX_VALUE));
        return rawEvents.stream()
            .map(this.eventMapper::parse)
            .toList();
    }

    @Override
    public void subscribePubSub(@NotNull BiConsumer<UUID, SSEQueueEvent<?>> handler) {
        this.pubSubMessageHandler = handler;
    }

    private void handlePubSubMessage(@NotNull UUID playerId, @NotNull String message) {
        SSEQueueEvent<?> event = this.eventMapper.parse(message);

        if (this.pubSubMessageHandler != null) {
            this.pubSubMessageHandler.accept(playerId, event);
        } else {
            log.debug("No handler registered for SSEQueueEvent for player {}", playerId);
        }
    }

    @Inject
    public void registerRedis() {
        this.redisPubSub.addListener(new SSEEventPublishEventAdapter());
        RedisPubSubCommands<String, String> redis = this.redisPubSub.sync();
        redis.psubscribe(redisChannelKey());
    }

    private class SSEEventPublishEventAdapter extends RedisPubSubAdapter<String, String> {
        @Override
        public void message(String pattern, String channel, String message) {
            Matcher matcher = EventServiceRedis.this.channelPattern.matcher(channel);
            if (!matcher.matches()) {
                return;
            }

            String playerIdStr = matcher.group("playerId");
            EventServiceRedis.this.handlePubSubMessage(UUID.fromString(playerIdStr), message);
        }
    }
}
