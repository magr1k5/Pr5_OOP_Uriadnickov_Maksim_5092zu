public class NoEffect implements EffectPolicy {
    @Override
    public void apply(Character character, Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Предмет не может быть пустым");
        }
        System.out.println("Предмет " + item.getName() + " не даёт эффектов");
    }
}