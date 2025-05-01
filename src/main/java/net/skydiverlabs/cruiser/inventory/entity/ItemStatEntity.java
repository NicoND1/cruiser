package net.skydiverlabs.cruiser.inventory.entity;

import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.skydiverlabs.cruiser.inventory.domain.ItemStat;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Entity
@Table
@Setter
@NoArgsConstructor
public class ItemStatEntity implements ItemStat {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String value;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull String getName() {
        return this.name;
    }

    @Override
    public @NotNull String getValue() {
        return this.value;
    }
}
