package map;
import cards.Card;
import cards.Defend;
import cards.DemonForm;
import cards.HeavyBlade;
import cards.ShrugItOff;
import cards.Strike;
import entities.Player;
import java.util.ArrayList;
import java.util.List;

import relics.Anchor;
import relics.BurningBlood;
import relics.Relic;

public class ShopNode extends SpireMapNode {
    private List<Card> cardsForSale;
    private List<Relic> relicsForSale;

    public ShopNode(int floor, int position) {
            super(floor, position, NodeType.SHOP);
        cardsForSale = new ArrayList<>(List.of(new Strike(), new Defend(),
        new HeavyBlade(), new ShrugItOff(), new DemonForm()));
        relicsForSale = new ArrayList<>(List.of(new BurningBlood(), new Anchor()));
    }

    public boolean buyCard(Player player, Card card) {
        int price = 50;
        if (!cardsForSale.contains(card) || player.getGold() < price) {
            return false;
        }
        player.setGold(player.getGold() - price);
        player.addCard(card);
        cardsForSale.remove(card);
        return true;
    }

    public boolean buyRelic(Player player, Relic relic) {
        int price = 120;
        if (!relicsForSale.contains(relic) || player.getGold() < price) {
            return false;
        }
        player.setGold(player.getGold() - price);
        player.addRelic(relic);
        relicsForSale.remove(relic);
        return true;
    }

    public boolean removeCard(Player player, Card card) {
        int price = 75;
        boolean isBasic = card instanceof Strike || card instanceof Defend;
        if (!isBasic || player.getGold() < price) {
            return false;
        }
        player.setGold(player.getGold() - price);
        player.removeCard(card);
        return true;
    }
}
