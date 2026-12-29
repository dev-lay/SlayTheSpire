package cards;

import entities.Enemy;
import entities.Player;

public abstract class AttackCard extends Card {
    private int damage;
    private DamageStrategy strategy;

    public AttackCard(String name, int energyCost, Rarity rarity, int damage,String description) {
        super(name, energyCost, CardType.ATTACK, rarity,description);
        this.damage = damage;
        this.strategy = new FlatDamageStrategy(damage);
    }
@Override
public String getDescription() {
    return "Deal " + getDamage() + " damage";
}
    public int calculateDamage(int strength) {
        return strategy.calculate(strength, 0);
    }

    @Override
    public void applyEffect(Player player, Enemy target) {
        target.takeDamage(calculateDamage(player.getStatusStacks("Strength")));
    }

    protected int getDamage() { return damage; }

    protected void setDamage(int damage) {
        this.damage = damage;
        this.strategy = new FlatDamageStrategy(damage);
    }

    protected void setStrategy(DamageStrategy strategy) {
        this.strategy = strategy;
    }
}
