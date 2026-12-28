package ui;

import engine.GameEngine;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;

public class CampfireView {
    private final VBox root = new VBox(30);

    public CampfireView(GameEngine engine, Runnable onLeave) {
        root.setAlignment(Pos.CENTER);
        UiKit.style(root);
        root.getStyleClass().add("campfire-screen");

        var p = engine.getPlayer();
        root.getChildren().addAll(
                UiKit.label("CAMPFIRE", "title"),
                UiKit.label("HP " + UiKit.hp(p) + " / " + UiKit.maxHp(p), "heading"),
                UiKit.button("REST (heal 30%)", () -> {
                    engine.rest();
                    onLeave.run();
                }),
                UiKit.button("MOVE ON", onLeave));
    }

    public Parent getRoot() { return root; }
}