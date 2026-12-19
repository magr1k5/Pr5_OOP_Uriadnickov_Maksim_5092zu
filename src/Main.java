import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Item sword = new Item(1, "Меч", 10.0);
        Item potion = new Item(2, "Зелье", 5.0);
        Item shield = new Item(3, "Щит", 8.0);
        System.out.println(sword);
        System.out.println(potion);
        System.out.println(shield);

        Character hero = new Character(1, "Магрик");

        System.out.println("Персонаж: " + hero.getName() + " (id=" + hero.getId() + ")");

        hero.addItem(sword, 1);
        hero.addItem(potion, 3);
        hero.addItem(shield, 2);

        hero.printInventory();
        System.out.println("Стоимость: " + hero.getTotalValue());

        EffectPolicy buff = new BuffEffect();
        buff.apply(hero, sword);
        System.out.println("Бонус атаки после баффа: " + hero.getAttackBonus());

        EffectPolicy noEff = new NoEffect();
        noEff.apply(hero, potion);

        QuestSnapshot snapshot = new QuestSnapshot(100, hero);
        snapshot.printSnapshot();

        hero.addItem(sword, 5);        // было 2, стало 7 мечей
        hero.removeItem(2);            // удалили зелье (id=2)
        hero.increaseAttackBonus(20);  // бонус 10 → 30

        hero.printInventory();
        System.out.println("Новый бонус: " + hero.getAttackBonus());

        System.out.println("=== Снимок после изменений ===");
        snapshot.printSnapshot();      // ← должен показать СТАРОЕ состояние

        System.out.println("=== Текущий инвентарь ===");
        hero.printInventory();         // ← покажет НОВОЕ состояние

        AbilitySource fromSword = new ItemAbilitySource(sword);
        AbilitySource fromSkill = new SkillAbilitySource("Стрельба из лука", 3);

        System.out.println(fromSword);   // ItemAbilitySource{...}
        System.out.println(fromSkill);   // SkillAbilitySource{...}

        int totalBonus = hero.getCurrentBonus(fromSword, fromSkill);
        System.out.println("Суммарный бонус от источников: " + totalBonus);

        hero.endTemporaryEffects();
        System.out.println("????? ????? ?????????? ????????: " + hero.getCurrentBonus(fromSword, fromSkill));

        List<EffectPolicy> policies = new ArrayList<>();
        policies.add(new BuffEffect());
        policies.add(new NoEffect());

        System.out.println("--- Применяем эффекты через список ---");
        for (EffectPolicy policy : policies) {
            policy.apply(hero, sword);
        }

    }
}