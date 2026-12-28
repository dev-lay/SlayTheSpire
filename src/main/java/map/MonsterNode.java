package map;

import cards.Card;
import cards.Defend;
import cards.DemonForm;
import cards.HeavyBlade;
import cards.ShrugItOff;
import cards.Strike;
import enemies.Cultist;
import enemies.JawWorm;
import enemies.RedLouse;
import java.util.List;
import java.util.Random;

public class MonsterNode extends CombatNode {
    private List<Card> rewardCards;

    public MonsterNode(int floor, int position) {
        super(floor, position, NodeType.MONSTER);
        goldReward = 20;
        rewardCards = List.of(new Strike(), new Defend(), new HeavyBlade(),
                new ShrugItOff(), new DemonForm());

        // Pick one of the three regular enemies.
        int choice = new Random().nextInt(3);
        if (choice == 0) {
            enemies.add(new JawWorm());
        } else if (choice == 1) {
            enemies.add(new Cultist());
        } else {
            enemies.add(new RedLouse());
        }
    }

    @Override
    public int getGold() {
        return goldReward;
    }

    public Card getNewCard() {
        int index = new Random().nextInt(rewardCards.size());
        return rewardCards.get(index);
    }
}
