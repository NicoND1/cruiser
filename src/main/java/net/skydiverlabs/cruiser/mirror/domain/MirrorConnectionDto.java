package net.skydiverlabs.cruiser.mirror.domain;

import jakarta.persistence.Embeddable;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Embeddable
public record MirrorConnectionDto(
    @NotNull UUID id,
    @NotNull String host,
    int port
) implements MirrorConnection {
}
