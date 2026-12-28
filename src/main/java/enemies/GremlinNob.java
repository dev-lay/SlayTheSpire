package enemies;
import entities.*;
/** Elite enemy: gains Strength each time the player plays a skill card. */
public class GremlinNob extends Enemy {

    private static final int START_HP = 84;
    private static final int ATTACK_DAMAGE = 14;
    private static final int SKILL_STRENGTH = 2;

    public GremlinNob() {
        super("Gremlin Nob", START_HP);
    }

    /** Call when the player plays a card of type SKILL. */
    public void onSkillPlayed() {
        addStatus(StatusEffect.STRENGTH, SKILL_STRENGTH);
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
