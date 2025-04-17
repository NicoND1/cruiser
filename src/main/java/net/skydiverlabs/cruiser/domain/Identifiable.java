package net.skydiverlabs.cruiser.domain;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
public interface Identifiable {
    @NotNull UUID getId();
}
