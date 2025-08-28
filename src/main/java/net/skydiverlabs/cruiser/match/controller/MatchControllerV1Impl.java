package net.skydiverlabs.cruiser.match.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.security.annotation.Secured;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.match.controller.MatchControllerV1;
import net.skydiverlabs.beater.match.domain.MatchConclusionDto;
import net.skydiverlabs.beater.match.domain.MatchCreateRequest;
import net.skydiverlabs.beater.match.domain.MatchDto;
import net.skydiverlabs.cruiser.match.entity.MatchEntity;
import net.skydiverlabs.cruiser.match.service.MatchService;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller("/match")
@Log4j2
public class MatchControllerV1Impl implements MatchControllerV1 {
    private final MatchService matchService;

    @Inject
    public MatchControllerV1Impl(MatchService matchService) {
        this.matchService = matchService;
    }

    @Override
    @Secured("ROLE_API")
    public HttpResponse<MatchDto> findMatch(@NotNull UUID id) {
        MatchEntity match = this.matchService.find(id).orElseThrow(EntityNotFoundException::new);
        return HttpResponse.ok(MatchDto.of(match));
    }

    @Override
    @Secured("ROLE_API")
    public HttpResponse<MatchDto> createMatch(@NotNull MatchCreateRequest createRequest) {
        log.info("Creating match from request: {}", createRequest);
        MatchDto match = this.matchService.create(createRequest);
        log.info("We have created a match: {}", match.getId());
        return HttpResponse.ok(match);
    }

    @Override
    @Secured("ROLE_API")
    public HttpResponse<Boolean> concludeMatch(@NotNull UUID id, @NotNull MatchConclusionDto conclusion) {
        this.matchService.conclude(id, conclusion);
        return HttpResponse.ok();
    }
}
