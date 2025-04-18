package net.skydiverlabs.cruiser.mirror.domain.object;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@NoArgsConstructor
@Serdeable
public class PersistedObjectDto implements PersistedObject {
    private UUID id;
    private String type;
    private Transform transform;
}
