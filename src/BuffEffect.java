public class BuffEffect implements EffectPolicy {
    @Override

    public void apply(Character character, Item item) {
        if (item == null) throw new IllegalArgumentException("...");
        int bonus = (int) item.getBaseValue();
        if (bonus > 0) {
            character.increaseAttackBonus(bonus);
            System.out.println("Предмет " + item.getName() + " усиливает персонажа на " + bonus);
        }
    }
}