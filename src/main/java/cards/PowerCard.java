package cards;

public abstract class PowerCard extends Card {
    public PowerCard(String name, int energyCost, Rarity rarity,String description) {
        super(name, energyCost, CardType.POWER, rarity,description);
    }
}
