package boss;

import interfaces.BossState;
import entities.IntentType;
import entities.Player;
/** Defensive Shell: the boss gains block and reflects thorns damage. */
public class DefensiveState implements BossState {

    private static final int SHELL_BLOCK = 20;
    private static final int SHELL_THORNS = 3;
    private static final int SHELL_TURNS = 2;

    private int turns = 0;

    /** The shell starts during the player's turn, so the intent changes too. */
    @Override
    public void enter(Guardian guardian) {
        guardian.setCurrentMode(Mode.DEFENSIVE);
        guardian.gainBlock(SHELL_BLOCK);
        guardian.setThorns(SHELL_THORNS);
        chooseIntent(guardian);
    }

    @Override
    public void onDamageTaken(Guardian guardian, int damage) {
        // damage does not change the mode in the Defensive Shell
    }

    /** After 2 turns in the shell, the boss goes back to Offensive Mode. */
    @Override
    public void chooseIntent(Guardian guardian) {
        if (turns < SHELL_TURNS) {
            guardian.setIntent(IntentType.DEFEND, SHELL_BLOCK);
            turns++;
        } else {
            guardian.setState(new OffensiveState());
            guardian.chooseIntent();
        }
    }

    /** The player takes the thorns damage when attacking. */
    @Override
    public void onAttacked(Guardian guardian, Player player) {
        player.takeDamage(guardian.getThorns());
    }
}
