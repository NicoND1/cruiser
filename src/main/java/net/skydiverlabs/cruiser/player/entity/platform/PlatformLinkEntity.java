package net.skydiverlabs.cruiser.player.entity.platform;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.skydiverlabs.cruiser.player.domain.platform.PlatformLink;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@Data
@NoArgsConstructor
public class PlatformLinkEntity implements PlatformLink {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne
    private PlatformEntity platform;

    @ManyToOne
    private PlayerEntity owner;

    @Column(nullable = false)
    private String identifier;
}
