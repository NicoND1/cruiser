package net.skydiverlabs.cruiser.player.entity.session;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.skydiverlabs.cruiser.mirror.domain.MirrorConnectionDto;
import net.skydiverlabs.cruiser.player.domain.session.Session;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@FilterDef(name="activeFilter", parameters = @ParamDef(name = "isActive", type=Boolean.class))
@Filter(name="activeFilter", condition = "state = 'INITIATED' OR state = 'CONNECTED'")
@Setter
@NoArgsConstructor
public class SessionEntity implements Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID id;

    @ManyToOne
    private PlayerEntity player;

    @Column
    @Embedded
    private MirrorConnectionDto mirrorConnection;

    @Column(nullable = false, unique = true)
    private String token;

    @Column(nullable = false)
    private State state;

    @Column(nullable = false)
    private boolean active; // TODO: use? (especially because of filters)

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull PlayerEntity getPlayer() {
        return this.player;
    }

    @Override
    public @NotNull MirrorConnectionDto getMirrorConnection() {
        return this.mirrorConnection;
    }

    @Override
    public @NotNull String getToken() {
        return this.token;
    }

    @Override
    public @NotNull State getState() {
        return this.state;
    }
}
