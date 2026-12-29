package cards;

import entities.Enemy;
import entities.Player;
import interfaces.CardCommand;

public abstract class Card implements CardCommand {
    private final String name;
    private final int energyCost;
    private boolean upgraded;
    private final CardType type;
    private final Rarity rarity;
    private final String description;
    protected Card(String name, int energyCost, CardType type, Rarity rarity,String description) {
        if (energyCost < 0 || energyCost > 3) {
            throw new IllegalArgumentException("Energy cost must be 0-3");
        }
        this.name = name;
        this.energyCost = energyCost;
        this.type = type;
        this.rarity = rarity;
        this.description=description;
    }

    public abstract void applyEffect(Player player, Enemy target);

    @Override
    public void execute(Player player, Enemy target) {
        applyEffect(player, target);
    }

    public void upgrade() {
        upgraded = true;
    }

    public String getName() { return upgraded ? name + "+" : name; }
    public int getEnergyCost() { return energyCost; }
    public boolean isUpgraded() { return upgraded; }
    public CardType getType() { return type; }
    public Rarity getRarity() { return rarity; }
    public String getDescription(){return description;}
}
