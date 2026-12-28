package map;

import enemies.GremlinNob;
import relics.Anchor;
import relics.Relic;

public class EliteNode extends CombatNode {
    private Relic relicReward;

    public EliteNode(int floor, int position) {
        super(floor, position, NodeType.ELITE);
        goldReward = 35;
        relicReward = new Anchor();
        enemies.add(new GremlinNob());
    }

    @Override
    public int getGold() {
        return goldReward;
    }

    public Relic getRelic() {
        return relicReward;
    }
}
