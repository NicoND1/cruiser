package net.skydiverlabs.cruiser.player.entity.platform;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import net.skydiverlabs.cruiser.player.domain.platform.PlatformLink;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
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

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull PlatformEntity getPlatform() {
        return this.platform;
    }

    @Override
    public @NotNull String getIdentifier() {
        return this.identifier;
    }
}
