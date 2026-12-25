package entities;

/** A status on a combatant, for example 3 stacks of Strength. */
public class StatusEffect {

    public static final String STRENGTH = "Strength";
    public static final String VULNERABLE = "Vulnerable";
    public static final String WEAK = "Weak";

    private String type;
    private int stacks;

    public StatusEffect(String type, int stacks) {
        this.type = type;
        this.stacks = stacks;
    }

    public void addStacks(int amount) {
        stacks += amount;
    }

    public String getType() {
        return type;
    }

    public int getStacks() {
        return stacks;
    }
}
