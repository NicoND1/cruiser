package net.skydiverlabs.cruiser.match.entity.queue;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.MapType;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.sync.RedisCommands;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import net.skydiverlabs.beater.match.domain.queue.QueueEntry;
import net.skydiverlabs.beater.match.domain.queue.QueueEntryCached;
import org.jetbrains.annotations.NotNull;

import java.util.Date;
import java.util.Map;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
public class QueueRepositoryImpl implements QueueRepository {
    private final StatefulRedisConnection<String, String> redis;
    private final ObjectMapper objectMapper;

    @Inject
    public QueueRepositoryImpl(StatefulRedisConnection<String, String> redis, ObjectMapper objectMapper) {
        this.redis = redis;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean contains(@NotNull UUID playerId) {
        RedisCommands<String, String> redis = this.redis.sync();
        return redis.sismember("queue:players", playerId.toString());
    }

    @Override
    public void add(@NotNull UUID playerId, @NotNull QueueEntry.Role role) {
        RedisCommands<String, String> redis = this.redis.sync();
        QueueEntryCached queueEntry = new QueueEntryCached(new Date(), role);
        MapType mapType = this.objectMapper.getTypeFactory().constructMapType(Map.class, String.class, String.class);
        Map<String, String> hash = this.objectMapper.convertValue(queueEntry, mapType);

        redis.multi();
        redis.hset("queue:player:" + playerId, hash);
        redis.sadd("queue:players", playerId.toString());
        redis.exec();
    }

    @Override
    public void remove(@NotNull UUID playerId) {
        RedisCommands<String, String> redis = this.redis.sync();

        redis.multi();
        redis.hdel("queue:player:" + playerId);
        redis.srem("queue:players", playerId.toString());
        redis.exec();
    }
}
