package net.skydiverlabs.cruiser.controller;

import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * @author Nico_ND1
 */
public interface FindService<T> { // TODO: still useful? Or just fix the headers in Unity WebRequests
    @NotNull String getHeaderKey();

    @NotNull Optional<T> find(@NotNull String rawKey);
}
