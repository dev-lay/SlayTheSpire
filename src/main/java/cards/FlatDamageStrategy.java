package cards;

public class FlatDamageStrategy implements DamageStrategy {
    private final int baseDamage;

    public FlatDamageStrategy(int baseDamage) {
        this.baseDamage = baseDamage;
    }

    @Override
    public int calculate(int strength, int vulnerableStacks) {
        return baseDamage + strength;
    }
}
