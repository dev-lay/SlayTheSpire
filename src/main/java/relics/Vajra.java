package relics;

import cards.Rarity;
import entities.Player;

public class Vajra extends RelicDecorator {
    private static final int STRENGTH = 1;

    public Vajra() {
        super(new Relic("Vajra", "+1 Strength at combat start", Rarity.COMMON) { });
    }

    @Override
    public void onCombatStart(Player player) {
        super.onCombatStart(player);
        player.addStatus("Strength", STRENGTH);
    }
}
