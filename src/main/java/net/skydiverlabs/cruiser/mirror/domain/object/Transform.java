package net.skydiverlabs.cruiser.mirror.domain.object;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Nico_ND1
 */
@Data
@NoArgsConstructor
public class Transform {
    private Vector3D position;
    private Quaternion rotation;
    private Vector3D scale;
}
