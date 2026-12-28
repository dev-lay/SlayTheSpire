package relics;

import cards.Rarity;
import entities.Player;

public class Anchor extends Relic {
    private static final int BLOCK = 10;

    public Anchor() {
        super("Anchor", "Start each combat with 10 Block", Rarity.COMMON);
    }

    @Override
    public void onCombatStart(Player player) {
        player.gainBlock(BLOCK);
    }
}
