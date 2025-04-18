package net.skydiverlabs.cruiser.controller;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * @author Nico_ND1
 */
public interface FindService<T> {
    @NotNull String getHeaderKey();

    @NotNull Optional<T> find(@NotNull String rawKey);
}
