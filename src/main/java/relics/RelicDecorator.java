package relics;

import entities.Player;

public abstract class RelicDecorator extends Relic {
    protected Relic wrappedRelic;

    public RelicDecorator(Relic wrappedRelic) {
        super(wrappedRelic.getName(), wrappedRelic.getDescription(), wrappedRelic.getRarity());
        this.wrappedRelic = wrappedRelic;
    }

    @Override
    public void onCombatStart(Player player) {
        wrappedRelic.onCombatStart(player);
    }

    @Override
    public void onCombatWin(Player player) {
        wrappedRelic.onCombatWin(player);
    }
}
