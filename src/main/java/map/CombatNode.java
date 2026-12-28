package map;

import entities.Enemy;
import java.util.ArrayList;
import java.util.List;

public abstract class CombatNode extends SpireMapNode {
    protected List<Enemy> enemies = new ArrayList<>();
    protected int goldReward;

    protected CombatNode(int floor, int position, NodeType nodeType) {
        super(floor, position, nodeType);
    }

    public int getGold() {
        return goldReward;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }
}
