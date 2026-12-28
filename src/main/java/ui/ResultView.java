package ui;

import cards.Card;
import engine.GameEngine;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.layout.*;
import relics.Relic;

public class ResultView {
    private final VBox root = new VBox(22);

    public ResultView(GameEngine engine, int goldBefore, int hpBefore,
                      int cardsBefore, int relicsBefore, Runnable onContinue) {
        root.setAlignment(Pos.CENTER);
        UiKit.style(root);
        var p = engine.getPlayer();

        if (p.isDead()) {
            root.getStyleClass().add("defeat-screen");
            root.getChildren().addAll(
                    UiKit.label("YOU LOST", "title"),
                    UiKit.label("The Spire has claimed " + p.getName(), "heading"),
                    UiKit.label("Floor reached: "
                            + (engine.getCurrentNode().getFloor() + 1), "info"),
                    UiKit.label("Gold " + p.getGold() + "   •   Cards "
                            + p.getDeck().size(), "energy"),
                    UiKit.button("NEW RUN", onContinue));
            return;
        }

        root.getChildren().addAll(
                UiKit.label("YOU WON!", "title"),
                UiKit.label("+" + (p.getGold() - goldBefore) + " gold", "energy"),
                UiKit.label("HP " + hpBefore + " → " + UiKit.hp(p), "heading"));

        HBox newCards = new HBox(14);
        newCards.setAlignment(Pos.CENTER);
        for (Card c : p.getDeck().subList(cardsBefore, p.getDeck().size())) {
            newCards.getChildren().add(UiKit.card(c, "NEW"));
        }
        root.getChildren().add(newCards);

        for (Relic r : p.getRelics().subList(relicsBefore, p.getRelics().size())) {
            root.getChildren().add(
                    UiKit.label("New relic: " + r.getName(), "heading"));
        }

        root.getChildren().add(UiKit.button("CONTINUE", onContinue));
    }

    public Parent getRoot() { return root; }
}