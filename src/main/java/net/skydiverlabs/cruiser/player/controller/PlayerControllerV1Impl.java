package net.skydiverlabs.cruiser.player.controller;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Controller;
import io.micronaut.security.annotation.Secured;
import jakarta.inject.Inject;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.log4j.Log4j2;
import net.skydiverlabs.beater.controller.AbstractController;
import net.skydiverlabs.beater.player.controller.PlayerControllerV1;
import net.skydiverlabs.beater.player.domain.Player;
import net.skydiverlabs.beater.player.domain.PlayerDto;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import net.skydiverlabs.cruiser.player.service.PlayerFindService;
import net.skydiverlabs.cruiser.player.service.PlayerService;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Controller("/player")
@Secured("ROLE_API")
@Log4j2
public class PlayerControllerV1Impl extends AbstractController implements PlayerControllerV1 {
    private final PlayerFindService findService;
    private final PlayerService service;

    @Inject
    public PlayerControllerV1Impl(PlayerFindService findService, PlayerService service) {
        this.findService = findService;
        this.service = service;
    }

    @Override
    public HttpResponse<PlayerDto> find(@NotNull UUID id) {
        PlayerEntity playerEntity = this.findService.find(id).orElseThrow(EntityNotFoundException::new);
        return response(playerEntity, PlayerDto::of, HttpResponse::ok);
    }

    @Override
    public HttpResponse<PlayerDto> find(@NotNull String name) {
        PlayerEntity playerEntity = this.findService.find(name).orElseThrow(EntityNotFoundException::new);
        return response(playerEntity, PlayerDto::of, HttpResponse::ok);
    }

    @Override
    public HttpResponse<PlayerDto> create(@NotNull String name) {
        Player player = this.service.create(name);
        return response(player, PlayerDto::of, HttpResponse::created);
    }
}
