package fr.aimcvent.paper.api.inventory;

public interface ReloadInventory<T extends Inventory> {
    void reload(T inventory);
}
