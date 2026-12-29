package cards;

import entities.Enemy;
import entities.Player;
import interfaces.TurnListener;

public class DemonForm extends PowerCard implements TurnListener {
    private static final int STRENGTH_PER_TURN = 2;

    private int strength = STRENGTH_PER_TURN;
    private boolean active;   

    public DemonForm() {
        super("Demon Form", 3, Rarity.RARE, "+2 Strength every turn");
    }

    @Override
    public void upgrade() {
        super.upgrade();
        strength = 3;
    }

    @Override
    public void applyEffect(Player player, Enemy target) {
        active = true;   // playing the card switches it on
    }

    @Override
    public void onTurnStart(Player player) {
        if (active) player.addStatus("Strength", strength);
    }

    @Override
    public String getDescription() {
        return "+" + strength + " Strength every turn";
    }

    public void reset() {
        active = false;   // switch off for the next fight
    }
}