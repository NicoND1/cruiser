package net.skydiverlabs.cruiser.player.service;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import jakarta.inject.Singleton;
import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.domain.platform.PlatformLink;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import net.skydiverlabs.cruiser.player.entity.PlayerRepository;
import net.skydiverlabs.cruiser.player.entity.platform.PlatformLinkEntity;
import net.skydiverlabs.cruiser.player.service.platform.PlatformService;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
public class PlayerServiceV1 implements PlayerService {
    private final PlayerRepository playerRepository;
    private final PlayerFindService playerFindService;
    private final PlatformService platformService;

    public PlayerServiceV1(
        PlayerRepository playerRepository,
        PlayerFindService playerFindService,
        PlatformService platformService
    ) {
        this.playerRepository = playerRepository;
        this.playerFindService = playerFindService;
        this.platformService = platformService;
    }

    @Override
    public @NotNull Player create(@NotNull String name) {
        if (this.playerFindService.find(name).isPresent()) {
            throw new HttpStatusException(HttpStatus.CONFLICT, "Player name already exists");
        }

        this.playerFindService.find("")

        PlayerEntity playerEntity = new PlayerEntity();
        playerEntity.setName(name);
        this.playerRepository.save(playerEntity);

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
