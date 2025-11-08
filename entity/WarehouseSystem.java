package entity;

import java.util.List;

public class WarehouseSystem {
    private List<Robot> robots;
    private List<Item> items;
    private List<Shelf> shelves;
    private List<Order> orders;

    public void assignRobot(Task task) { /* ... */ }
    public void manageInventory() { /* ... */ }
    public Report generateReport() { return new Report(); }
}

