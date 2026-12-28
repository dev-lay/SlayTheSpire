package deck;
import cards.Card;
import cards.CardType;
import cards.ShrugItOff;
import interfaces.TurnListener;
import entities.Player;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DeckManager {
    private final List<Card> drawPile = new ArrayList<>();
    private final List<Card> handPile = new ArrayList<>();
    private final List<Card> discardPile = new ArrayList<>();
    private final List<TurnListener> activePowers = new ArrayList<>();
    public void startCombat(List<Card> deck) {
        drawPile.clear();
        handPile.clear();
        discardPile.clear();
        activePowers.clear();
        drawPile.addAll(deck);
        Collections.shuffle(drawPile);
    }

    public void drawCards(int count) {
        for (int i = 0; i < count; i++) {
            if (drawPile.isEmpty()) {
                reshuffleDiscardIntoDraw();
            }
            if (drawPile.isEmpty()) {
                return;
            }
            handPile.add(drawPile.remove(drawPile.size() - 1));
        }
    }

    public void playFromHand(Card card) {
        if (!handPile.remove(card)) {
            throw new IllegalArgumentException("Card is not in hand");
        }
        if (card instanceof ShrugItOff) {
            drawCards(((ShrugItOff) card).getCardsToDraw());
        }
        if (card.getType() != CardType.POWER) {
            discardPile.add(card);
        } else if (card instanceof TurnListener) {
            activePowers.add((TurnListener) card);
        }
    }

    public void triggerTurnStart(Player player) {
        for (TurnListener power : activePowers) {
            power.onTurnStart(player);
        }
    }

    public void discardHand() {
        discardPile.addAll(handPile);
        handPile.clear();
    }

    public void reshuffleDiscardIntoDraw() {
        drawPile.addAll(discardPile);
        discardPile.clear();
        Collections.shuffle(drawPile);
    }

    public List<Card> getHandPile() {
        return Collections.unmodifiableList(handPile);
    }
}
