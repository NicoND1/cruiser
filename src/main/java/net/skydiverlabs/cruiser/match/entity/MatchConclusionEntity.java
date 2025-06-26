package net.skydiverlabs.cruiser.match.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.skydiverlabs.beater.match.domain.MatchConclusion;
import net.skydiverlabs.beater.match.domain.MatchParticipant;
import org.hibernate.annotations.CreationTimestamp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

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
public class MatchConclusionEntity implements MatchConclusion {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @CreationTimestamp
    private Date time;

    @Column(nullable = false)
    @Enumerated(EnumType.ORDINAL)
    private Status status;

    @Column
    private String context;

    @OneToMany(fetch = FetchType.EAGER)
    private List<MatchParticipantEntity> winners;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull Date getTime() {
        return this.time;
    }

    @Override
    public @NotNull Status getStatus() {
        return this.status;
    }

    @Override
    public @Nullable String getContext() {
        return this.context;
    }

    @Override
    public @Nullable List<MatchParticipant> getWinners() {
        return this.winners.stream().map(MatchParticipant.class::cast).toList();
    }
}
