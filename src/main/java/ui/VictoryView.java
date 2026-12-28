package ui;
import engine.GameEngine;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;

public class VictoryView {
    private final VBox root = new VBox(30);

    public VictoryView(GameEngine engine, Runnable onMainMenu) {
        root.setAlignment(Pos.CENTER);
        UiKit.style(root);
        var p = engine.getPlayer();
        root.getChildren().addAll(
                UiKit.label("VICTORY!", "title"),
                UiKit.label(p.getName() + " has conquered the Spire", "heading"),
                UiKit.label("HP " + UiKit.hp(p) + " / " + UiKit.maxHp(p)
                        + "   •   Gold " + p.getGold(), "energy"),
                UiKit.button("MAIN MENU", onMainMenu));
    }

    public Parent getRoot() { return root; }
}