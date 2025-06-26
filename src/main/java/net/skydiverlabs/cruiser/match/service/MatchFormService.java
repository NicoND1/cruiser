package net.skydiverlabs.cruiser.match.service;

import net.skydiverlabs.beater.match.domain.MatchDto;
import org.jetbrains.annotations.NotNull;

/**
 * @author Nico_ND1
 */
public interface MatchFormService {
    void form(@NotNull MatchDto match);
}
