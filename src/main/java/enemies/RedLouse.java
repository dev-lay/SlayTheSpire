package enemies;
import entities.*;
/** Attacks, and gains block the first time it is hit. */
public class RedLouse extends Enemy {

    private static final int START_HP = 13;
    private static final int ATTACK_DAMAGE = 6;
    private static final int FIRST_HIT_BLOCK = 5;

    private boolean gainedBlock;

    public RedLouse() {
        super("Red Louse", START_HP);
        this.gainedBlock = false;
    }

    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);
        if (damage > 0 && !gainedBlock && !isDead()) {
            gainBlock(FIRST_HIT_BLOCK);
            gainedBlock = true;
        }
    }

    @Override
    public void chooseIntent() {
        setIntent(IntentType.ATTACK, ATTACK_DAMAGE);
    }

    @Override
    public void executeIntent(Player player) {
        super.executeIntent(player);
    }
}
