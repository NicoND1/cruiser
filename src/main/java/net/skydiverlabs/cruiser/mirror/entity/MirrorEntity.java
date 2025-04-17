package net.skydiverlabs.cruiser.mirror.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.player.domain.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Date;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@Data
@NoArgsConstructor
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
    public @NotNull Collection<Player> getPlayers() {
        throw new UnsupportedOperationException();
    }
}
