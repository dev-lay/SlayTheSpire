package entities;

/** Base class of all enemies. An enemy shows its intent, then executes it. */
public abstract class Enemy extends Combatant {

    private IntentType currentIntent;
    private int intentAmount;

    public Enemy(String name, int maxHp) {
        super(name, maxHp);
        setIntent(IntentType.ATTACK, 0);
    }

    /** Call once at the start of each player turn. Each enemy has its own choice. */
    public void chooseIntent() {
        setIntent(IntentType.ATTACK, 5);
    }

    /** Default behaviour of each intent. Each enemy can override it. */
    public void executeIntent(Player player) {
        switch (currentIntent) {
            case ATTACK:
                player.takeDamage(getIntentAmount());
                break;
            case BUFF:
                addStatus(StatusEffect.STRENGTH, intentAmount);
                break;
            case DEFEND:
                gainBlock(intentAmount);
                break;
            case DEBUFF:
                player.addStatus(StatusEffect.VULNERABLE, intentAmount);
                break;
        }
    }

    /** Strength adds damage, Weak removes 25% of the damage. */
    private int calculateDamage() {
        int damage = intentAmount + getStatusStacks(StatusEffect.STRENGTH);
        if (getStatusStacks(StatusEffect.WEAK) > 0) {
            damage = damage * 3 / 4;
        }
        return Math.max(0, damage);
    }

    protected void setIntent(IntentType intent, int amount) {
        this.currentIntent = intent;
        this.intentAmount = amount;
    }

    public IntentType getIntent() {
        return currentIntent;
    }

    /** The number shown above the enemy. For an attack, it is the real damage. */
    public int getIntentAmount() {
        if (currentIntent == IntentType.ATTACK) {
            return calculateDamage();
        }
        return intentAmount;
    }
}
