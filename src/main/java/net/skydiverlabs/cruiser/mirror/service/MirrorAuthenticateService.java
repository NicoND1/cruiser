package net.skydiverlabs.cruiser.mirror.service;

import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * @author Nico_ND1
 */
public interface MirrorAuthenticateService {
    @NotNull Mirror authenticateServer(@NotNull MirrorConnection connection);

    boolean authenticateClient(@Nullable MirrorConnection connection, @NotNull String sessionToken);
}
