import java.util.List;

public class Character  {
    private final int id;
    private final String name;
    private final Inventory inventory;
    private int attackBonus = 0;
    public Character(int id , String name) {
        this.id = id;

        if (name == null || name.isEmpty())
        {

            throw new IllegalArgumentException("Имя не может быть пустым: ");
        }
        else{
            this.name = name;
        }

        this.inventory = new Inventory();
    }

    public void addItem(Item item , int quantity) {
        inventory.addItem(item , quantity);
    }
    public void removeItem(int itemId) {
        inventory.removeItem(itemId);
    }
    public void changeQuantity(int itemId, int newQuantity) {
        inventory.changeQuantity(itemId , newQuantity);
    }
    public double getTotalValue() {
        return inventory.getTotalValue();
    }
    public void printInventory() {
        inventory.printInventory();
    }

    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }

    public int getAttackBonus() {
        return attackBonus;
    }

    public void increaseAttackBonus(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Ошибка Усиление должно быть положительным ");
        }
        this.attackBonus += amount;
    }

    public List<QuestItemSnapshot> createInventorySnapshot() {
        return inventory.createSnapshot();
    }
}