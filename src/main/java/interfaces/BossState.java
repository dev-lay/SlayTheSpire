package interfaces;
import entities.Player;
import boss.Guardian;
/** State pattern: each mode of the Guardian has its own behaviour. */
public interface BossState {

    void enter(Guardian guardian);

    void onDamageTaken(Guardian guardian, int damage);

    void chooseIntent(Guardian guardian);

    void onAttacked(Guardian guardian, Player player);
}
