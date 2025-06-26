package net.skydiverlabs.cruiser.match.service;

import jakarta.inject.Singleton;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.match.controller.SSEQueueEvent;
import net.skydiverlabs.beater.match.domain.MatchDto;
import net.skydiverlabs.beater.match.domain.MatchParticipant;
import net.skydiverlabs.beater.mirror.domain.MirrorConnection;
import net.skydiverlabs.cruiser.match.domain.MatchFoundEventData;
import net.skydiverlabs.cruiser.match.service.queue.QueueService;
import net.skydiverlabs.cruiser.match.service.sse.SSEEventPublisherService;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import net.skydiverlabs.cruiser.player.service.session.SessionService;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class MatchFormServiceImpl implements MatchFormService {
    private final SessionService sessionService;
    private final SSEEventPublisherService publisherService;
    private final QueueService queueService;

    public MatchFormServiceImpl(SessionService sessionService, SSEEventPublisherService publisherService, QueueService queueService) {
        this.sessionService = sessionService;
        this.publisherService = publisherService;
        this.queueService = queueService;
    }

    @Override
    public void form(@NotNull MatchDto match) {
        MirrorConnection mirror = match.getMirrorConnection();
        for (MatchParticipant participant : match.getParticipants()) {
            log.info("Match participant: {} ({})", participant.getPlayer().getId(), participant.getPlayer().getName());

            Session session = this.sessionService.createSession(participant.getPlayer(), mirror); // TODO: error handling for existing sessions
            MatchFoundEventData matchFoundData = new MatchFoundEventData(match, session.getToken());

            this.publisherService.publish(participant.getPlayer().getId(), new SSEQueueEvent<>(SSEQueueEvent.Type.MATCH_FOUND, matchFoundData));

            this.queueService.remove(participant.getPlayer().getId());
        }
    }
}
