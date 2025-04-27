package net.skydiverlabs.cruiser.player.domain.wallet;

import io.micronaut.core.annotation.Introspected;
import io.micronaut.serde.annotation.Serdeable;
import net.skydiverlabs.cruiser.domain.Identifiable;
import org.jetbrains.annotations.NotNull;

@Serdeable
@Introspected
public interface Currency extends Identifiable {
    @NotNull String getName();

    long getAmount();
}