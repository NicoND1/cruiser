package net.skydiverlabs.cruiser.mirror.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.skydiverlabs.cruiser.mirror.domain.Mirror;
import net.skydiverlabs.cruiser.player.domain.Player;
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
@Setter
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

    @Column
    private boolean active;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull String getHost() {
        return this.host;
    }

    @Override
    public int getPort() {
        return this.port;
    }

    @Override
    public @NotNull Date getLastUpdate() {
        return this.lastUpdate;
    }

    public boolean isActive() {
        return this.active;
    }

    @Override
    public @NotNull Collection<Player> getPlayers() {
        return List.of();
        //throw new UnsupportedOperationException();
    }
}
