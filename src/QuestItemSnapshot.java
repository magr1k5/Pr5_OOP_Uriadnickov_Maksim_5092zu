public class QuestItemSnapshot {

    private final String itemName;
    private final int quantity;
    private final double baseValue;

    public QuestItemSnapshot(String itemName , int quantity , double baseValue ) {
        if ( itemName == null || itemName.isEmpty()) {
            throw new IllegalArgumentException("Предмет не может быть пустым");
        }
        else {
            this.itemName = itemName;
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество не может быть меньше 0");
        }
        else {
            this.quantity = quantity;
        }
        this.baseValue = baseValue;

    }

    public String getItemName() {
        return itemName;
    }
    public int getQuantity() {
        return quantity;
    }
    public double getBaseValue() {
        return baseValue;
    }

    @Override
    public String toString() {
        return "Item{name=" + itemName + ", quantity='" + quantity + "', baseValue=" + baseValue + "}";
    }




}