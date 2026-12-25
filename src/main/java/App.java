import atlantafx.base.theme.Dracula;
import engine.GameEngine;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import ui.MainMenuView;

public class App extends Application {
    private Stage stage;
    private final GameEngine engine = new GameEngine();
    public void start(Stage stage) {
        this.stage = stage;
        showMainMenu();
        stage.setTitle("Slay the Spire");
        stage.show();
    }

    public void showMainMenu() {
        MainMenuView menu = new MainMenuView(engine, () -> showMapScreen());
        stage.setScene(new Scene(menu.getRoot(), 800, 600));
    }

    public void showMapScreen() {
        Label welcome = new Label("Welcome, " + engine.getPlayer() + "! (Map goes here)");
        welcome.setStyle("-fx-font-size: 22px; -fx-text-fill: white;");
        StackPane mapPlaceholder = new StackPane(welcome);
        mapPlaceholder.setStyle("-fx-background-color: #1e1e2e;");

        stage.setScene(new Scene(mapPlaceholder, 800, 600));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
