package net.skydiverlabs.cruiser.match.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.skydiverlabs.beater.match.domain.Match;
import net.skydiverlabs.beater.match.domain.MatchConclusion;
import net.skydiverlabs.beater.match.domain.MatchParticipant;
import net.skydiverlabs.beater.mirror.domain.MirrorConnection;
import net.skydiverlabs.beater.mirror.domain.MirrorConnectionDto;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@Setter
@NoArgsConstructor
public class MatchEntity implements Match {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @CreationTimestamp
    private Date timeCreated;

    @Column
    private Date timeStarted;

    @UpdateTimestamp
    private Date timeUpdated;

    @OneToOne(orphanRemoval = true, cascade = CascadeType.ALL)
    private MatchConclusionEntity conclusion;

    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MatchParticipantEntity> participants;

    /*@Column
    @Embedded
    private MirrorConnectionDto mirrorConnection;*/ // TODO: embed it, is somehow broke even though it works in SessionEntity

    @Column(nullable = false)
    private String mirrorHost;

    @Column(nullable = false)
    private int mirrorPort;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull List<MatchParticipant> getParticipants() {
        return this.participants.stream().map(MatchParticipant.class::cast).toList();
    }

    public @NotNull Optional<MatchParticipantEntity> findParticipant(@NotNull UUID playerId) {
        return this.participants.stream()
            .filter(participant -> participant.getPlayer().getId().equals(playerId))
            .findFirst();
    }

    @Override
    public @NotNull Date getTimeCreated() {
        return this.timeCreated;
    }

    @Override
    public @Nullable Date getTimeStarted() {
        return this.timeStarted;
    }

    @Override
    public @Nullable Date getTimeUpdated() {
        return this.timeUpdated;
    }

    @Override
    public @Nullable MatchConclusion getConclusion() {
        return this.conclusion;
    }

    @Override
    public @NotNull MirrorConnection getMirrorConnection() {
        return new MirrorConnectionDto(this.mirrorHost, this.mirrorPort);
    }
}
