package net.skydiverlabs.cruiser.inventory.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.skydiverlabs.cruiser.inventory.domain.Item;
import net.skydiverlabs.cruiser.inventory.domain.ItemStat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity
@Table
@Setter
@NoArgsConstructor
public class ItemEntity implements Item {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String unityName;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private int price;

    @Column(nullable = false)
    private int weight;

    @OneToMany(orphanRemoval = true, fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private List<ItemStatEntity> itemStats;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull String getUnityName() {
        return this.unityName;
    }

    @Override
    public @NotNull String getDescription() {
        return this.description;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public int getWeight() {
        return this.weight;
    }

    @Override
    public @NotNull Collection<ItemStat> getItemStats() {
        return this.itemStats.stream().map(ItemStat.class::cast).toList();
    }

    public @Nullable List<ItemStatEntity> getItemStatEntities() {
        return this.itemStats;
    }
}