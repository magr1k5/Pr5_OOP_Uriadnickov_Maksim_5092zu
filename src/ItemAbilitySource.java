public class ItemAbilitySource implements AbilitySource {
    private final Item item;

    public ItemAbilitySource(Item item) {
        if (item == null)
        {
            throw new IllegalArgumentException("Предмет не может быть пустым");
        }
        this.item = item;

    }
    public int getAttackBonus() {
        return (int) item.getBaseValue();
    }

    @Override
    public String  toString() {
        return "ItemAbilitySource{предмет=" + item.getName() + ", бонус=" + getAttackBonus() + "}";
    }
}
