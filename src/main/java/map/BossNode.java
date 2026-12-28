package map;

import boss.Guardian;
import relics.BurningBlood;
import relics.Relic;

public class BossNode extends CombatNode {
    private Relic relicReward;

    public BossNode(int floor, int position) {
        super(floor, position, NodeType.BOSS);
        goldReward = 100;
        relicReward = new BurningBlood();
        enemies.add(new Guardian());
    }

    @Override
    public int getGold() {
        return goldReward;
    }

    public Relic getRelic() {
        return relicReward;
    }
}
