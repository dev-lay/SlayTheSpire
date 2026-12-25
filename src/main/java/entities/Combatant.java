package entities;

import java.util.ArrayList;
import java.util.List;

/** Base class of everything that fights: the player and the enemies. */
public abstract class Combatant {

    private String name;
    private int hp;
    private int maxHp;
    private int block;
    private List<StatusEffect> statusEffects;

    public Combatant(String name, int maxHp) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp;
        this.block = 0;
        this.statusEffects = new ArrayList<>();
    }

    /** Block absorbs the damage first, the rest is removed from the hp. */
    public void takeDamage(int damage) {
        if (damage <= 0) {
            return;
        }
        // Vulnerable: 50% more damage
        if (getStatusStacks(StatusEffect.VULNERABLE) > 0) {
            damage = damage * 3 / 2;
        }
        int absorbed = Math.min(block, damage);
        block -= absorbed;
        hp = Math.max(0, hp - (damage - absorbed));
    }

    public void gainBlock(int amount) {
        if (amount > 0) {
            block += amount;
        }
    }

    /** Call at the start of this combatant's turn: unused block is lost. */
    public void resetBlock() {
        block = 0;
    }

    public void heal(int amount) {
        if (amount > 0) {
            hp = Math.min(maxHp, hp + amount);
        }
    }

    public boolean isDead() {
        return hp <= 0;
    }

    /** Adds stacks to an existing status, or creates the status. */
    public void addStatus(String type, int stacks) {
        for (StatusEffect effect : statusEffects) {
            if (effect.getType().equals(type)) {
                effect.addStacks(stacks);
                if (effect.getStacks() == 0) {
                    statusEffects.remove(effect);
                }
                return;
            }
        }
        if (stacks != 0) {
            statusEffects.add(new StatusEffect(type, stacks));
        }
    }

    /** Returns 0 if the combatant does not have this status. */
    public int getStatusStacks(String type) {
        for (StatusEffect effect : statusEffects) {
            if (effect.getType().equals(type)) {
                return effect.getStacks();
            }
        }
        return 0;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getBlock() {
        return block;
    }
}
