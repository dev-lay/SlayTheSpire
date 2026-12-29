package cards;

import entities.Enemy;
import entities.Player;

public class HeavyBlade extends AttackCard {
    private static final int STRENGTH_MULTIPLIER = 3;

    public HeavyBlade() {
        super("Heavy Blade", 2, Rarity.COMMON, 14,"Deal 14 damage + Strength x3");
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
    private int multiplier = STRENGTH_MULTIPLIER;

@Override
public void upgrade() {
    super.upgrade();
    multiplier = 5;
    setStrategy(new StrengthScalingStrategy(getDamage(), multiplier));
}

@Override
public String getDescription() {
    return "Deal " + getDamage() + " damage + Strength x" + multiplier;
}
}
