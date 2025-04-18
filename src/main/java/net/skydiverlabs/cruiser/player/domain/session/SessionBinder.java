package net.skydiverlabs.cruiser.player.domain.session;

import io.micronaut.core.convert.ArgumentConversionContext;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.bind.binders.AnnotatedRequestArgumentBinder;
import io.micronaut.http.exceptions.HttpStatusException;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import net.skydiverlabs.cruiser.player.entity.session.SessionEntity;
import net.skydiverlabs.cruiser.player.service.session.SessionFindService;

import java.util.Optional;

/**
 * @author Nico_ND1
 */
@Singleton
public class SessionBinder implements AnnotatedRequestArgumentBinder<Authenticated, Session> {
    private final SessionFindService findService;

    @Inject
    public SessionBinder(SessionFindService findService) {
        this.findService = findService;
    }

    @Override
    public Class<Authenticated> getAnnotationType() {
        return Authenticated.class;
    }

    @Override
    public BindingResult<Session> bind(ArgumentConversionContext<Session> context, HttpRequest<?> source) {
        if (source.getHeaders().contains("Session-Token")) {
            String token = source.getHeaders().get("Session-Token");

            Optional<SessionEntity> sessionOptional = this.findService.findSession(token);
            if (sessionOptional.isEmpty()) {
                throw new HttpStatusException(HttpStatus.UNAUTHORIZED, "Session not found");
            }

            SessionEntity session = sessionOptional.get();

            if (source.getHeaders().contains("Player-Id")) {
                String playerId = source.getHeaders().get("Player-Id");
                if (!session.getPlayer().getId().toString().equals(playerId)) {
                    throw new HttpStatusException(HttpStatus.UNAUTHORIZED, "Player ID does not match session");
                }
            }

            return () -> Optional.of(session);
        }
        return BindingResult.unsatisfied();
    }
}
