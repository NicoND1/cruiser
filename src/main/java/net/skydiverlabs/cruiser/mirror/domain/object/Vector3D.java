package net.skydiverlabs.cruiser.mirror.domain.object;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Nico_ND1
 */
@Data
@NoArgsConstructor
@Serdeable
public class Vector3D {
    private float x;
    private float y;
    private float z;
}
