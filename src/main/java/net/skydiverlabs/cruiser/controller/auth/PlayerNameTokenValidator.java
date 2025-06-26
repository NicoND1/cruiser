package net.skydiverlabs.cruiser.controller.auth;

import io.micronaut.context.annotation.Requires;
import io.micronaut.core.annotation.NonNull;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.core.async.publisher.Publishers;
import io.micronaut.http.HttpRequest;
import io.micronaut.security.authentication.Authentication;
import io.micronaut.security.token.validator.TokenValidator;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import net.skydiverlabs.cruiser.player.service.PlayerFindService;
import org.reactivestreams.Publisher;

import java.util.List;

/**
 * @author Nico_ND1
 */
@Singleton
@Requires(property = "security.player-name.enabled", notEquals = "false")
public class PlayerNameTokenValidator implements TokenValidator<HttpRequest<?>> {
    private final PlayerFindService playerFindService;

    @Inject
    public PlayerNameTokenValidator(PlayerFindService playerFindService) {
        this.playerFindService = playerFindService;
    }

    @Override
    public @NonNull Publisher<Authentication> validateToken(@NonNull String token, @Nullable HttpRequest<?> request) {
        if (request.getHeaders().contains("PLAYER-NAME")) {
            return this.playerFindService.find(token)
                .map(player -> Publishers.just(Authentication.build(player.getId().toString(), List.of("PLAYER"))))
                .orElseGet(() -> Publishers.just(new IllegalStateException("Player not found for token: " + token)));
        }
        return Publishers.empty();
    }
}
