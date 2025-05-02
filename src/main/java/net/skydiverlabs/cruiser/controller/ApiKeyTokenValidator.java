package net.skydiverlabs.cruiser.controller;

import io.micronaut.context.annotation.Requires;
import io.micronaut.context.annotation.Value;
import io.micronaut.core.annotation.NonNull;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.core.async.publisher.Publishers;
import io.micronaut.http.HttpRequest;
import io.micronaut.security.authentication.Authentication;
import io.micronaut.security.token.validator.TokenValidator;
import jakarta.inject.Singleton;
import lombok.extern.log4j.Log4j2;
import org.reactivestreams.Publisher;

import java.util.List;

/**
 * @author Nico_ND1
 */
@Singleton
@Requires(property = "security.api-token.enabled", notEquals = "false")
@Log4j2
public class ApiKeyTokenValidator implements TokenValidator<HttpRequest<?>> {
    @Value("${security.api-token.value}")
    private String validApiToken;

    @Override
    public @NonNull Publisher<Authentication> validateToken(@NonNull String token, @Nullable HttpRequest<?> request) {
        log.info("Validating API token: {} with {}", token, validApiToken);
        if (token.equals(this.validApiToken)) {
            return Publishers.just(Authentication.build("ApiToken", List.of("ROLE_API")));
        }
        return Publishers.empty();
    }
}
