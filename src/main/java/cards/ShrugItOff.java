package cards;

import entities.Enemy;
import entities.Player;

public class ShrugItOff extends SkillCard {
    private static final int CARDS_TO_DRAW = 1;
    private final int blocks = 8;

    public ShrugItOff() {
        super("Shrug It Off", 1, Rarity.COMMON,"Gain 8 Block. Draw 1 card");
    }

    @Override
    public void applyEffect(Player player, Enemy target) {
        player.gainBlock(blocks);
    }

    public int getCardsToDraw() { return CARDS_TO_DRAW; }
}
