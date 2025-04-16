package net.skydiverlabs.cruiser.player.service.session;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.exceptions.HttpStatusException;
import jakarta.inject.Singleton;
import net.skydiverlabs.cruiser.player.domain.Player;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import net.skydiverlabs.cruiser.player.entity.session.SessionRepository;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
@Singleton
public class SessionServiceV1 implements SessionService {
    private final SessionRepository sessionRepository;
    private final SessionFindService sessionFindService;

    public SessionServiceV1(SessionRepository sessionRepository, SessionFindService sessionFindService) {
        this.sessionRepository = sessionRepository;
        this.sessionFindService = sessionFindService;
    }

    @Override
    public @NotNull Session createSession(@NotNull Player player) {
        if (this.sessionFindService.findSession(player).isPresent()) {
            throw new HttpStatusException(HttpStatus.CONFLICT, "Player already has a session");
        }
        throw new UnsupportedOperationException(); // TODO
    }

    @Override
    public void disbandSession(@NotNull Player player, boolean disconnected) {

    }
}
