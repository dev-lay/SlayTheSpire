package cards;

public abstract class SkillCard extends Card {
    public SkillCard(String name, int energyCost, Rarity rarity) {
        super(name, energyCost, CardType.SKILL, rarity);
    }
}
