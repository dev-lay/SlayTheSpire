package cards;

import entities.Enemy;
import entities.Player;

public class Strike extends AttackCard {
    private static final int UPGRADED_DAMAGE = 9;

    public Strike() {
        super("Strike", 1, Rarity.COMMON, 6);
    }

    @Override
    public void upgrade() {
        super.upgrade();
        setDamage(UPGRADED_DAMAGE);
    }

    @Override
    public void applyEffect(Player player, Enemy target) {
        super.applyEffect(player, target);
    }
}
