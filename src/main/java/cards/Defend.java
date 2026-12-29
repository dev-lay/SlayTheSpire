package cards;

import entities.Enemy;
import entities.Player;

public class Defend extends SkillCard {
    private int blocks = 5;

    public Defend() {
        super("Defend", 1, Rarity.COMMON,"Gain 5 Block");
    }

    @Override
    public void upgrade() {
        super.upgrade();
        blocks = 8;
    }
    @Override
public String getDescription() {
    return "Gain " + blocks + " Block";
}
    @Override
    public void applyEffect(Player player, Enemy target) {
        player.gainBlock(blocks);
    }
}
