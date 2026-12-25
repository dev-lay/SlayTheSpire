package enemies;
import entities.Enemy;
import entities.Player;
import entities.IntentType;
/** Alternates between an attack and a block or buff. */
public class JawWorm extends Enemy {

    private static final int START_HP = 42;
    private static final int ATTACK_DAMAGE = 11;
    private static final int BUFF_STRENGTH = 3;
    private static final int DEFEND_BLOCK = 6;

    private boolean attacked;

    public JawWorm() {
        super("Jaw Worm", START_HP);
        this.attacked = false;
    }

    @Override
    public void chooseIntent() {
        if (!attacked) {
            setIntent(IntentType.ATTACK, ATTACK_DAMAGE);
        } else if (Math.random() < 0.5) {
            setIntent(IntentType.BUFF, BUFF_STRENGTH);
        } else {
            setIntent(IntentType.DEFEND, DEFEND_BLOCK);
        }
    }

    @Override
    public void executeIntent(Player player) {
        super.executeIntent(player);
        attacked = (getIntent() == IntentType.ATTACK);
    }
}
