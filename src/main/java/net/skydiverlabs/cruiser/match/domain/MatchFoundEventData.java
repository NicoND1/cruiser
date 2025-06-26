package net.skydiverlabs.cruiser.match.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.skydiverlabs.beater.match.domain.MatchDto;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Serdeable
public class MatchFoundEventData {
    private MatchDto match;
    private String sessionToken;
}
