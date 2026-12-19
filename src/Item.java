public class Item {
    private final int id;
    private final String name;
    private final double baseValue;

    public Item(int id , String name , double baseValue) {

        this.id = id;

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        else {
            this.name = name;
        }

        if( baseValue < 0) {
            throw new IllegalArgumentException("Ценность не может быть отрицательной");
        }
        else{
            this.baseValue = baseValue;
        }

    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getBaseValue() {
        return baseValue;
    }
    @Override
    public String toString() {
        return "Item{id=" + id + ", name='" + name + "', baseValue=" + baseValue + "}";
    }


}

