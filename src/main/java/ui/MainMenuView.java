package ui;
import atlantafx.base.theme.Styles;
import engine.GameEngine;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class MainMenuView {
    private final VBox root;
    public MainMenuView(GameEngine engine, Runnable onStartGame) {
        Label title = new Label("SLAY THE SPIRE");
        title.getStyleClass().add(Styles.TITLE_1);

        TextField nameInput = new TextField();
        nameInput.setPromptText("Enter your name...");
        nameInput.setMaxWidth(220);

        Button startBtn = new Button("Start Playing");
        startBtn.getStyleClass().addAll(Styles.ACCENT,Styles.LARGE);

        // Link GUI input -> GameEngine -> Switch Screen
        startBtn.setOnAction(e -> {
            engine.startNewRun(nameInput.getText());
            onStartGame.run();
        });

        root = new VBox(18, title, nameInput, startBtn);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #1e1e2e;");
    }

    public Parent getRoot() {
        return root;
    }
}