package ui;

import engine.GameEngine;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class MainMenuView {

    private static final int TITLE_DEPTH = 5;

    private final StackPane root;

    public MainMenuView(GameEngine engine, Runnable onStartGame) {
        StackPane title = new StackPane();
        for (int i = TITLE_DEPTH; i > 0; i--) {
            Label layer = new Label("SLAY THE SPIRE");
            layer.getStyleClass().add("game-title-depth");
            layer.setTranslateY(i);
            title.getChildren().add(layer);
        }
        Label titleFace = new Label("SLAY THE SPIRE");
        titleFace.getStyleClass().add("game-title");
        title.getChildren().add(titleFace);

        Label subtitle = new Label("ASCEND • FIGHT • SURVIVE");
        subtitle.getStyleClass().add("game-subtitle");

        TextField nameInput = new TextField();
        nameInput.setPromptText("Enter your name...");
        nameInput.setMaxWidth(270);
        nameInput.getStyleClass().add("player-name");

        Button startBtn = new Button("BEGIN YOUR ASCENT");
        startBtn.getStyleClass().add("start-button");

        startBtn.setOnAction(e -> {
            engine.startNewRun(nameInput.getText());
            onStartGame.run();
        });

        Label footer = new Label("THE SPIRE AWAITS...");
        footer.getStyleClass().add("game-footer");

        VBox card = new VBox(22, title, subtitle, nameInput, startBtn, footer);
        card.setAlignment(Pos.CENTER);
        card.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        card.getStyleClass().add("menu-card");

        root = new StackPane(card);
        root.getStyleClass().add("main-menu");

        root.getStylesheets().add(
            getClass().getResource("/mainMenu.css").toExternalForm()
        );
    }

    public Parent getRoot() {
        return root;
    }
}
