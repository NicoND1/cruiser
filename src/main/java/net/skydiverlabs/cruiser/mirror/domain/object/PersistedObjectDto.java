package net.skydiverlabs.cruiser.mirror.domain.object;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Data
@NoArgsConstructor
public class PersistedObjectDto implements PersistedObject {
    private UUID id;
    private String type;
    private Transform transform;
}
