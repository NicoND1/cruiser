package net.skydiverlabs.cruiser.inventory.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.skydiverlabs.cruiser.inventory.domain.InventoryItem;
import net.skydiverlabs.cruiser.inventory.domain.Item;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * @author Nico_ND1
 */
@Entity
@Table
@Setter
@NoArgsConstructor
public class InventoryItemEntity implements InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private ItemEntity item;

    @Column(nullable = false)
    private int amount;

    @Override
    public @NotNull UUID getId() {
        return this.id;
    }

    @Override
    public @NotNull Item getItem() {
        return this.item;
    }

    @Override
    public int getAmount() {
        return this.amount;
    }
}
