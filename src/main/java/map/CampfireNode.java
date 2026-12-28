package map;
import cards.Card;
import entities.Player;

public class CampfireNode extends SpireMapNode {
    private final double REST_PERCENT = 0.3;
    private boolean used = false; // true after one choice

    public CampfireNode(int floor, int position) {
        super(floor, position, NodeType.CAMPFIRE);
    }

    public void upgradeCard(Card card) {
        if (used) {
            return;
        }
        card.upgrade();
        used = true;
    }

    public void rest(Player player) {
        int amount = (int) (player.getMaxHp() * REST_PERCENT);
        if (used) {
            return;
        }
        player.heal(amount);
        used = true;
    }
}
