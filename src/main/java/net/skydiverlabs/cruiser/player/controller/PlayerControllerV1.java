package net.skydiverlabs.cruiser.player.controller;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import net.skydiverlabs.cruiser.player.domain.PlayerDto;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import net.skydiverlabs.cruiser.player.service.PlayerFindService;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller
public class PlayerControllerV1 {
    private final PlayerFindService findService;

    @Inject
    public PlayerControllerV1(PlayerFindService findService) {
        this.findService = findService;
    }

    @Get("/player/{id}")
    public @NotNull PlayerDto findPlayer(
        @NotNull @PathVariable UUID id
    ) {
        PlayerEntity playerEntity = this.findService.find(id).orElseThrow(EntityNotFoundException::new);
        return PlayerDto.of(playerEntity);
    }
}
