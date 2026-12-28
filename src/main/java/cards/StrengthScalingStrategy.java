package cards;

public class StrengthScalingStrategy implements DamageStrategy {
    private final int baseDamage;
    private final int multiplier;

    public StrengthScalingStrategy(int baseDamage, int multiplier) {
        this.baseDamage = baseDamage;
        this.multiplier = multiplier;
    }

    @Override
    public int calculate(int strength, int vulnerableStacks) {
        return baseDamage + strength * multiplier;
    }
}
