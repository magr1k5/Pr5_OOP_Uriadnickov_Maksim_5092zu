public class SkillAbilitySource implements AbilitySource {
    private final String skillName;
    private final int bonus;

    public SkillAbilitySource(String skillName, int bonus) {
        if (skillName == null || skillName.isEmpty())
        {
            throw new IllegalArgumentException("Способность не может быть пустой");
        }
        this.skillName = skillName;
        if (bonus <= 0)
        {
            throw new IllegalArgumentException("Бонус не может быть отрицательным");
        }
        this.bonus = bonus;
    }

    public int getAttackBonus() {
        return  bonus;
    }

    @Override
    public String  toString() {
        return "SkillAbilitySource{навык=" + skillName + ", бонус=" + bonus + "}";
    }
}
