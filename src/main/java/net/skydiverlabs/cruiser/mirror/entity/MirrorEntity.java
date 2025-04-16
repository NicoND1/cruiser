package net.skydiverlabs.cruiser.mirror.entity;

import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.player.domain.Player;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@Data
@NoArgsConstructor
@Accessors(fluent = true)
public class MirrorEntity implements Mirror {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String host;

    @Column
    private int port;

    @Column(nullable = false)
    private Date lastUpdate;

    @Override
    public @NotNull Collection<Player> players() {
        return List.of();
    }
}
