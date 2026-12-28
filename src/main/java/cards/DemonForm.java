package cards;

import entities.Enemy;
import entities.Player;
import interfaces.TurnListener;
public class DemonForm extends PowerCard implements TurnListener {
    private static final int STRENGTH_PER_TURN = 2;

    public DemonForm() {
        super("Demon Form", 3, Rarity.RARE);
    }

    @Override
    public void onTurnStart(Player player) {
        player.addStatus("Strength", STRENGTH_PER_TURN);
    }

    @Override
    public void applyEffect(Player player, Enemy target) {
    }
}
