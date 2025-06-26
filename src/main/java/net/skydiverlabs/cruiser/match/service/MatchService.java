package net.skydiverlabs.cruiser.match.service;

import net.skydiverlabs.beater.match.domain.MatchConclusionDto;
import net.skydiverlabs.beater.match.domain.MatchCreateRequest;
import net.skydiverlabs.beater.match.domain.MatchDto;
import net.skydiverlabs.cruiser.match.entity.MatchEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface MatchService {
    @NotNull Optional<MatchEntity> find(@NotNull UUID id);

    @NotNull MatchDto create(@NotNull MatchCreateRequest createRequest);

    void conclude(@NotNull UUID id, @NotNull MatchConclusionDto conclusion);
}
