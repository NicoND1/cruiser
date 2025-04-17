package net.skydiverlabs.cruiser.player.entity.platform;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.skydiverlabs.cruiser.player.domain.platform.Platform;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@Data
@NoArgsConstructor
public class PlatformEntity implements Platform {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;
}
