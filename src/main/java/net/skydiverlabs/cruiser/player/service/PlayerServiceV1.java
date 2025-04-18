package net.skydiverlabs.cruiser.player.service;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import jakarta.inject.Singleton;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.domain.platform.PlatformLink;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import net.skydiverlabs.cruiser.player.entity.PlayerRepository;
import net.skydiverlabs.cruiser.player.entity.platform.PlatformLinkEntity;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
@Log4j2
public class PlayerServiceV1 implements PlayerService {
    private final PlayerRepository playerRepository;
    private final PlayerFindService playerFindService;

    public PlayerServiceV1(
        PlayerRepository playerRepository,
        PlayerFindService playerFindService
    ) {
        this.playerRepository = playerRepository;
        this.playerFindService = playerFindService;
    }

    @Override
    public @NotNull Player create(@NotNull String name) {
        if (this.playerFindService.find(name).isPresent()) {
            throw new HttpStatusException(HttpStatus.CONFLICT, "Player name already exists");
        }

        log.debug("Creating player with name: {}", name);

        PlayerEntity playerEntity = new PlayerEntity();
        playerEntity.setName(name);
        this.playerRepository.save(playerEntity);

        log.debug("Created player: {}", playerEntity);

        return playerEntity;
    }

    @Override
    public @NotNull PlatformLink addPlatformLink(@NotNull UUID id, @NotNull String platformName, @NotNull String identifier) {
        // TODO

        //PlayerEntity playerEntity = this.playerFindService.find(id).orElseThrow(EntityNotFoundException::new);
        //PlatformEntity platformEntity = this.platformService.find(platformName).orElseThrow(EntityNotFoundException::new);

        PlatformLinkEntity linkEntity = new PlatformLinkEntity();

        //playerEntity.platformLinks().add(linkEntity);
        return linkEntity;
    }

    @Override
    public void removePlatformLink(@NotNull UUID id, @NotNull String platformName) {
        // TODO
    }
}
