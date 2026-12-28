package ui;

import cards.*;
import engine.GameEngine;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.*;

public class ShopView {
    private final VBox root = new VBox(30);

    public ShopView(GameEngine engine, Runnable onLeave) {
        root.setAlignment(Pos.CENTER);
        UiKit.style(root);

        var gold = UiKit.label("", "energy");
        gold.setText("Gold " + engine.getPlayer().getGold());

        HBox stock = new HBox(20);
        stock.setAlignment(Pos.CENTER);
        Card[] cards = { new Strike(), new Defend(), new ShrugItOff() };
        int[] prices = { 40, 40, 60 };

        for (int i = 0; i < cards.length; i++) {
            Card card = cards[i];
            int price = prices[i];
            Button item = UiKit.card(card, price + " gold");
            item.setOnAction(e -> {
                if (engine.buyCard(card, price)) {
                    item.setDisable(true); // one of each
                    gold.setText("Gold " + engine.getPlayer().getGold());
                }
            });
            stock.getChildren().add(item);
        }

        root.getChildren().addAll(
                UiKit.label("THE MERCHANT", "title"), gold, stock,
                UiKit.button("LEAVE SHOP", onLeave));
    }

    public Parent getRoot() { return root; }
}