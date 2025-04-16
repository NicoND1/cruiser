package net.skydiverlabs.cruiser.player.entity.platform;

import net.skydiverlabs.cruiser.player.domain.platform.Platform;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@Data
@NoArgsConstructor
@Accessors(fluent = true)
public class PlatformEntity implements Platform {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @Column(nullable = false)
    private String name;
}
