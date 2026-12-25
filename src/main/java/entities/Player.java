package entities;

import cards.Card;
import relics.Relic;
import java.util.ArrayList;
import java.util.List;

/** The player: a combatant with energy, gold, a deck and relics. */
public class Player extends Combatant {

    private static final int MAX_ENERGY = 3;

    private int energy;
    private int gold;
    private List<Card> deck;
    private List<Relic> relics;

    public Player(String name, int maxHp) {
        super(name, maxHp);
        this.energy = MAX_ENERGY;
        this.gold = 0;
        this.deck = new ArrayList<>();
        this.relics = new ArrayList<>();
    }

    public void resetEnergy() {
        energy = MAX_ENERGY;
    }

    public void spendEnergy(int amount) {
        if (amount < 0 || amount > energy) {
            throw new IllegalArgumentException("Not enough energy");
        }
        energy -= amount;
    }

    public int getEnergy() {
        return energy;
    }

    public void setGold(int gold) {
        if (gold < 0) {
            throw new IllegalArgumentException("Gold cannot be negative");
        }
        this.gold = gold;
    }

    public int getGold() {
        return gold;
    }

    public void addCard(Card card) {
        deck.add(card);
    }

    public void removeCard(Card card) {
        deck.remove(card);
    }

    public void addRelic(Relic relic) {
        relics.add(relic);
    }

    /** Returns a copy, so the deck only changes with addCard and removeCard. */
    public List<Card> getDeck() {
        return new ArrayList<>(deck);
    }

    public List<Relic> getRelics() {
        return new ArrayList<>(relics);
    }
}
