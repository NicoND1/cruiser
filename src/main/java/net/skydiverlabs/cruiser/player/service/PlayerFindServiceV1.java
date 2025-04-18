package net.skydiverlabs.cruiser.player.service;

import io.micronaut.cache.annotation.CachePut;
import jakarta.inject.Singleton;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import net.skydiverlabs.cruiser.player.entity.PlayerRepository;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Singleton
public class PlayerFindServiceV1 implements PlayerFindService {
    private final PlayerRepository playerRepository;

    public PlayerFindServiceV1(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    @CachePut("playerId")
    public @NotNull Optional<PlayerEntity> find(@NotNull UUID id) {
        return this.playerRepository.findById(id);
    }

    @Override
    @CachePut("playerName")
    public @NotNull Optional<PlayerEntity> find(@NotNull String name) {
        return this.playerRepository.findByName(name);
    }
}
