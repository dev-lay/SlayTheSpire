package ui;

import cards.Card;
import engine.GameEngine;
import entities.*;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class CombatView {
    private final GameEngine engine;
    private final Runnable onCombatEnd;
    private final VBox root = new VBox(35);

    public CombatView(GameEngine engine, Runnable onCombatEnd) {
        this.engine = engine;
        this.onCombatEnd = onCombatEnd;
        root.setAlignment(Pos.CENTER);
        UiKit.style(root);
        refresh();
    }

    public Parent getRoot() { return root; }

    private void refresh() {
        Player p = engine.getPlayer();
        Enemy e = engine.getCurrentEnemy();

        VBox hero = UiKit.fighter(p.getName(), UiKit.hp(p),
                UiKit.maxHp(p), UiKit.block(p));
        VBox foe = UiKit.fighter(UiKit.name(e), UiKit.hp(e),
                UiKit.maxHp(e), UiKit.block(e));
        foe.getStyleClass().add("enemy-panel");
     foe.getChildren().add(0, Icons.enemy(e));

String type = UiKit.intent(e);
int amount = e.getIntentAmount();
HBox intent = new HBox(8, Icons.intent(type),
        UiKit.label(type + (amount > 0 ? " " + amount : ""), "intent"));
intent.setAlignment(Pos.CENTER);
foe.getChildren().add(intent);

        HBox arena = new HBox(150, hero, foe);
        arena.setAlignment(Pos.CENTER);

        HBox hand = new HBox(14);
        hand.setAlignment(Pos.CENTER);
        for (Card c : engine.getHand()) {
            Button card = UiKit.card(c, "");
            card.setDisable(p.getEnergy() < c.getEnergyCost());
            card.setOnAction(ev -> {
                engine.playCard(c, engine.getCurrentEnemy());
                update();
            });
            hand.getChildren().add(card);
        }

        HBox controls = new HBox(40,
                UiKit.label("Energy " + p.getEnergy(), "energy"),
                UiKit.button("END TURN", () -> {
                    engine.endTurn();
                    update();
                }));
        controls.setAlignment(Pos.CENTER);

        root.getChildren().setAll(arena, hand, controls);
    }

    private void update() {
        if (engine.getCurrentEnemy() == null) onCombatEnd.run();
        else refresh();
    }
}