package boss;
import interfaces.BossState;
import entities.Player;
import entities.IntentType;
/** Offensive Mode: heavy attacks, until the boss has taken enough damage. */
public class OffensiveState implements BossState {

    private static final int HEAVY_DAMAGE = 18;

    @Override
    public void enter(Guardian guardian) {
        guardian.setCurrentMode(Mode.OFFENSIVE);
        guardian.setDamageTaken(0);
        guardian.setThorns(0);
    }

    /** When the threshold is reached, the boss goes into its Defensive Shell. */
    @Override
    public void onDamageTaken(Guardian guardian, int damage) {
        guardian.setDamageTaken(guardian.getDamageTaken() + damage);
        if (guardian.getDamageTaken() >= guardian.getDamageThreshold()) {
            guardian.setState(new DefensiveState());
        }
    }

    @Override
    public void chooseIntent(Guardian guardian) {
        guardian.setIntent(IntentType.ATTACK, HEAVY_DAMAGE);
    }

    @Override
    public void onAttacked(Guardian guardian, Player player) {
        // no thorns in Offensive Mode
    }
}
