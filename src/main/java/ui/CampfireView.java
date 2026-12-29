package ui;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import cards.Card;
import engine.GameEngine;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;


public class CampfireView {
    private final GameEngine engine;
    private final Runnable onLeave;
    private final VBox root = new VBox(25);

    public CampfireView(GameEngine engine, Runnable onLeave) {
        this.engine = engine;
        this.onLeave = onLeave;
        root.setAlignment(Pos.CENTER);
        UiKit.style(root);
        root.getStyleClass().add("campfire-screen");
        showChoices();
    }

    public Parent getRoot() { return root; }

    private void showChoices() {
        var p = engine.getPlayer();

        Button rest = UiKit.button("REST (heal 30%)", () -> {
            if (engine.rest()) onLeave.run();
        });
        Button smith = UiKit.button("SMITH (upgrade a card)", this::showDeck);
        smith.setDisable(p.getDeck().stream().allMatch(Card::isUpgraded));

        root.getChildren().setAll(
                UiKit.label("CAMPFIRE", "title"),
                UiKit.label("HP " + UiKit.hp(p) + " / " + UiKit.maxHp(p), "heading"),
                rest,
                smith,
                UiKit.button("MOVE ON", onLeave));
    }

    private void showDeck() {
    Map<String, Card> first = new LinkedHashMap<>();
    Map<String, Integer> count = new HashMap<>();
    for (Card c : engine.getPlayer().getDeck()) {
        if (c.isUpgraded()) continue;
        first.putIfAbsent(c.getName(), c);
        count.merge(c.getName(), 1, Integer::sum);
    }

    FlowPane cards = new FlowPane(16, 20);
    cards.setAlignment(Pos.CENTER);
    cards.setPadding(new Insets(20));

    for (Card c : first.values()) {
        Button card = UiKit.card(c, "UPGRADE (x" + count.get(c.getName()) + ")");
        card.setOnAction(e -> {
            if (engine.upgradeCard(c)) onLeave.run();
        });
        cards.getChildren().add(card);
    }

    ScrollPane scroll = new ScrollPane(cards);
    scroll.setFitToWidth(true);
    scroll.setPrefHeight(280);
    scroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

    root.getChildren().setAll(
            UiKit.label("CHOOSE A CARD", "title"),
            scroll,
            UiKit.button("BACK", this::showChoices));
}
}