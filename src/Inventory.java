import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private final List<InventoryItem> items;

    public Inventory() {
        this.items = new ArrayList<>();
    }

    public void addItem(Item item , int quantity) {
        if (item != null && quantity >= 1) {
            for (InventoryItem current : items ) {
                if (current.getItem().getId() == item.getId()) {
                    current.increase(quantity);
                    return;
                }

            }
            InventoryItem newItem = new InventoryItem(item , quantity);
            items.add(newItem);
        }
        else {
            throw new IllegalArgumentException("Ошибка предмет и количество не может быть пустым: ");
        }
    }

    public void removeItem(int itemId) {
        int indexToRemove = -1;

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getItem().getId() == itemId) {
                indexToRemove = i;
                break;
            }
        }
        if (indexToRemove != -1) {
            items.remove(indexToRemove);
        }
    }

    public void changeQuantity(int itemId, int newQuantity) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getItem().getId() == itemId) {
                if (newQuantity <= 0) {
                    items.remove(i);
                    return;
                }
                else {
                    items.get(i).setQuantity(newQuantity);
                    return;
                }

            }
        }
    }

    public double getTotalValue() {
        double sum = 0;
        for (InventoryItem current : items) {
            sum += current.getTotalValue();
        }
        return sum;
    }

    public void printInventory() {
        System.out.println("Инвентарь: ");
        for (InventoryItem current : items) {
            System.out.println(current);
        }
        System.out.println("Общая стоимость: " + getTotalValue());
    }

    public List<QuestItemSnapshot> createSnapshot() {
        List<QuestItemSnapshot> snapshots = new ArrayList<>();
        for (InventoryItem item : items) {
            snapshots.add(new QuestItemSnapshot(
                    item.getItem().getName(),
                    item.getQuantity(),
                    item.getItem().getBaseValue()
            ));
        }
        return snapshots;
    }


}