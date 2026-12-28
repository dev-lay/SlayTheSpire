package enemies;
import entities.*;
/** Buffs its Strength on the first turn, then attacks. */
public class Cultist extends Enemy {

    private static final int START_HP = 50;
    private static final int ATTACK_DAMAGE = 6;
    private static final int BUFF_STRENGTH = 3;

    private boolean buffed;

    public Cultist() {
        super("Cultist", START_HP);
        this.buffed = false;
    }

    @Override
    public void chooseIntent() {
        if (!buffed) {
            setIntent(IntentType.BUFF, BUFF_STRENGTH);
        } else {
            setIntent(IntentType.ATTACK, ATTACK_DAMAGE);
        }
    }

    @Override
    public void executeIntent(Player player) {
        super.executeIntent(player);
        buffed = true;
    }
}
