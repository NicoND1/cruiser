package net.skydiverlabs.cruiser.match.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.beater.match.controller.MatchControllerV1;
import net.skydiverlabs.beater.match.controller.SSEQueueEvent;
import net.skydiverlabs.beater.match.domain.MatchConclusionDto;
import net.skydiverlabs.beater.match.domain.MatchCreateRequest;
import net.skydiverlabs.beater.match.domain.MatchDto;
import net.skydiverlabs.beater.match.domain.MatchParticipant;
import net.skydiverlabs.cruiser.match.entity.MatchEntity;
import net.skydiverlabs.cruiser.match.service.MatchService;
import net.skydiverlabs.cruiser.match.service.sse.SSEEventPublisherService;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller
public class MatchControllerV1Impl implements MatchControllerV1 {
    private final MatchService matchService;
    private final SSEEventPublisherService publisherService;

    @Inject
    public MatchControllerV1Impl(MatchService matchService, SSEEventPublisherService publisherService) {
        this.matchService = matchService;
        this.publisherService = publisherService;
    }

    @Override
    public HttpResponse<MatchDto> findMatch(@NotNull UUID id) {
        MatchEntity match = this.matchService.find(id).orElseThrow(EntityNotFoundException::new);
        return HttpResponse.ok(MatchDto.of(match));
    }

    @Override
    public HttpResponse<MatchDto> createMatch(@NotNull MatchCreateRequest createRequest) {
        MatchDto match = this.matchService.create(createRequest);

        for (MatchParticipant participant : match.getParticipants()) {
            this.publisherService.publish(participant.getPlayer().getId(), new SSEQueueEvent<>(SSEQueueEvent.Type.MATCH_FOUND, match));
        }

        return HttpResponse.ok(match);
    }

    @Override
    public HttpResponse<Boolean> concludeMatch(@NotNull UUID id, @NotNull MatchConclusionDto conclusion) {
        this.matchService.conclude(id, conclusion);
        return HttpResponse.ok();
    }
}
