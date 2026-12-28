package relics;

import cards.Rarity;
import entities.Player;

public class BurningBlood extends Relic {
    private static final int HEAL_AMOUNT = 6;

    public BurningBlood() {
        super("Burning Blood", "Heal 6 HP after winning a combat", Rarity.COMMON);
    }

    @Override
    public void onCombatWin(Player player) {
        player.heal(HEAL_AMOUNT);
    }
}
