package net.skydiverlabs.cruiser.match.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.skydiverlabs.beater.match.domain.MatchParticipant;
import net.skydiverlabs.beater.player.domain.Player;
import net.skydiverlabs.cruiser.player.entity.PlayerEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@Setter
@NoArgsConstructor
public class MatchParticipantEntity implements MatchParticipant {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private PlayerEntity player;

    @Column
    private String team;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull Player getPlayer() {
        return this.player;
    }

    @Override
    public @Nullable String getTeam() {
        return this.team;
    }
}
