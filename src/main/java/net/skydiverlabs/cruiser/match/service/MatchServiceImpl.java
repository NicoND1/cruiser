package net.skydiverlabs.cruiser.match.service;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.match.domain.MatchConclusionDto;
import net.skydiverlabs.beater.match.domain.MatchCreateRequest;
import net.skydiverlabs.beater.match.domain.MatchDto;
import net.skydiverlabs.beater.match.domain.MatchParticipant;
import net.skydiverlabs.beater.mirror.domain.Mirror;
import net.skydiverlabs.beater.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.cruiser.match.entity.MatchConclusionEntity;
import net.skydiverlabs.cruiser.match.entity.MatchEntity;
import net.skydiverlabs.cruiser.match.entity.MatchParticipantEntity;
import net.skydiverlabs.cruiser.match.entity.MatchRepository;
import net.skydiverlabs.cruiser.mirror.service.MirrorFindService;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import net.skydiverlabs.cruiser.player.service.PlayerFindService;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class MatchServiceImpl implements MatchService {
    private final MatchRepository repository;
    private final PlayerFindService playerFindService;
    private final MirrorFindService mirrorFindService;
    private final MatchFormService matchFormService;

    @Inject
    public MatchServiceImpl(MatchRepository repository, PlayerFindService playerFindService, MirrorFindService mirrorFindService, MatchFormService matchFormService) {
        this.repository = repository;
        this.playerFindService = playerFindService;
        this.mirrorFindService = mirrorFindService;
        this.matchFormService = matchFormService;
    }

    @Override
    public @NotNull Optional<MatchEntity> find(@NotNull UUID id) {
        return this.repository.findById(id);
    }

    @Override
    @Transactional
    public @NotNull MatchDto create(@NotNull MatchCreateRequest createRequest) {
        Mirror mirror = this.mirrorFindService.findEmptyMirror().orElseThrow(() -> new HttpStatusException(HttpStatus.SERVICE_UNAVAILABLE, "No empty mirror available"));

        MatchEntity match = new MatchEntity();
        //match.setMirrorConnection(MirrorConnectionDto.of(mirror)); // TODO: see MatchEntity
        match.setMirrorHost(mirror.getHost());
        match.setMirrorPort(mirror.getPort());

        List<MatchParticipantEntity> participantEntities = new ArrayList<>();
        for (UUID playerId : createRequest.getTeamMapping().keySet()) {
            PlayerEntity player = this.playerFindService.find(playerId).orElseThrow(EntityNotFoundException::new);

            String preferredTeam = createRequest.getTeamMapping().get(playerId);

            MatchParticipantEntity matchParticipant = new MatchParticipantEntity();
            matchParticipant.setPlayer(player);
            matchParticipant.setTeam(preferredTeam);

            participantEntities.add(matchParticipant);
        }
        match.setParticipants(participantEntities);

        match = this.repository.save(match);

        MatchDto matchDto = MatchDto.of(match);
        this.matchFormService.form(matchDto);
        return matchDto;
    }

    @Override
    public void conclude(@NotNull UUID id, @NotNull MatchConclusionDto conclusion) {
        MatchEntity match = find(id).orElseThrow(EntityNotFoundException::new);
        if (match.getConclusion() != null) {
            throw new HttpStatusException(HttpStatus.PRECONDITION_FAILED, "Match conclusion already set");
        }

        MatchConclusionEntity conclusionEntity = new MatchConclusionEntity();
        conclusionEntity.setContext(conclusion.getContext());
        conclusionEntity.setTime(conclusion.getTime());
        conclusionEntity.setStatus(conclusion.getStatus());

        List<MatchParticipantEntity> winners = null;
        if (conclusion.getWinners() != null) {
            winners = new ArrayList<>();

            for (MatchParticipant winner : conclusion.getWinners()) {
                Optional<MatchParticipantEntity> participant = match.findParticipant(winner.getPlayer().getId());
                if (participant.isPresent()) {
                    winners.add(participant.get());
                } else {
                    log.warn("Match participant {} not found in match {}", winner.getPlayer().getId(), id);
                }
            }
        }
        conclusionEntity.setWinners(winners);

        match.setConclusion(conclusionEntity);
        this.repository.save(match);
    }
}
