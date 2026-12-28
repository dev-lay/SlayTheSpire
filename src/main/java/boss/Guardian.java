package boss;
import interfaces.BossState;
import entities.Enemy;
import entities.Player;
/** The floor boss. Its behaviour depends on its current state. */
public class Guardian extends Enemy {

    private static final int MAX_HP = 240;
    private static final int DAMAGE_THRESHOLD = 30;

    private Mode currentMode;
    private int damageTaken;
    private int damageThreshold;
    private int thorns;
    private BossState state;

    public Guardian() {
        super("The Guardian", MAX_HP);
        this.damageThreshold = DAMAGE_THRESHOLD;
        setState(new OffensiveState());
    }

    public void setState(BossState state) {
        this.state = state;
        state.enter(this);
    }

    @Override
    public void takeDamage(int damage) {
        int hpBefore = getHp();
        super.takeDamage(damage);
        int hpLost = hpBefore - getHp();
        if (hpLost > 0 && !isDead()) {
            state.onDamageTaken(this, hpLost);
        }
    }

    /** Call when the player plays a card of type ATTACK on the boss. */
    public void onAttacked(Player player) {
        state.onAttacked(this, player);
    }

    @Override
    public void chooseIntent() {
        state.chooseIntent(this);
    }

    @Override
    public void executeIntent(Player player) {
        super.executeIntent(player);
    }

    public Mode getCurrentMode() {
        return currentMode;
    }

    public void setCurrentMode(Mode mode) {
        this.currentMode = mode;
    }

    public int getDamageTaken() {
        return damageTaken;
    }

    public void setDamageTaken(int damageTaken) {
        this.damageTaken = damageTaken;
    }

    public int getDamageThreshold() {
        return damageThreshold;
    }

    public int getThorns() {
        return thorns;
    }

    public void setThorns(int thorns) {
        this.thorns = thorns;
    }
}
