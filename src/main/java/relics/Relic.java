package relics;

import cards.Rarity;
import entities.Player;

public abstract class Relic {
    private final String name;
    private final String description;
    private final Rarity rarity;

    public Relic(String name, String description, Rarity rarity) {
        this.name = name;
        this.description = description;
        this.rarity = rarity;
    }

    public void onCombatStart(Player player) {
    }

    public void onCombatWin(Player player) {
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Rarity getRarity() { return rarity; }
}
