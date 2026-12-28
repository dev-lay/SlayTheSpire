package cards;

import entities.Enemy;
import entities.Player;

public class HeavyBlade extends AttackCard {
    private static final int STRENGTH_MULTIPLIER = 3;

    public HeavyBlade() {
        super("Heavy Blade", 2, Rarity.COMMON, 14);
        setStrategy(new StrengthScalingStrategy(getDamage(), STRENGTH_MULTIPLIER));
    }

    @Override
    public int calculateDamage(int strength) {
        return super.calculateDamage(strength);
    }

    @Override
    public void applyEffect(Player player, Enemy target) {
        super.applyEffect(player, target);
    }
}
