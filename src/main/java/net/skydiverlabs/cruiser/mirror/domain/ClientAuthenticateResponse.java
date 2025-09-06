package net.skydiverlabs.cruiser.mirror.domain;

import io.micronaut.serde.annotation.Serdeable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Nico_ND1
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Serdeable
public class ClientAuthenticateResponse {
    private boolean authenticated;
    private boolean admin;
}
