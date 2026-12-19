public class InventoryItem {

    private final Item item;
    private int quantity;

    public InventoryItem(Item item , int quantity) {
        if (item == null)
        {
            throw new IllegalArgumentException("Предмет не может быть пустым");
        }
        this.item = item;
        if  (quantity < 1)
        {
            throw new IllegalArgumentException("Количество не может быть меньше 1");
        }
        this.quantity = quantity;

    }

    public Item getItem() {
        return item;
    }
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if ( quantity > 0) {
            this.quantity = quantity;
        }
        else {
            throw new IllegalArgumentException("Количество не может быть меньше 1");
        }
    }

    public double getTotalValue() {
        return item.getBaseValue() * quantity;
    }
    public void increase(int q) {
        if (q < 1) {
            throw new IllegalArgumentException("Нельзя увиличить предмет менее чем на 1");
        }
        this.quantity += q;
    }

    @Override
    public String toString() {
        return "InventoryItem{item=" + item.getName() + ", quantity=" + quantity + ", totalValue=" + getTotalValue() + "}";
    }


}