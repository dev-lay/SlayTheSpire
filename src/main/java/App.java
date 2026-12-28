import engine.GameEngine;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import map.SpireMapNode;
import ui.*;

public class App extends Application {
    private Stage stage;
    private Scene scene; 
    private final GameEngine engine = new GameEngine();

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        showMainMenu();
        stage.setTitle("Slay the Spire");
        stage.show();
    }

    public void showMainMenu() {
        MainMenuView menu = new MainMenuView(engine, () -> showMapScreen());
        scene = new Scene(menu.getRoot(), 800, 600);
        stage.setScene(scene);
    }

    public void showMapScreen() {
        MapView map = new MapView(engine, () -> enterNode());
        scene.setRoot(map.getRoot());
        //stage.setWidth(900);
        //stage.setHeight(700);
    }

    public void enterNode() {
        SpireMapNode node = engine.getCurrentNode();
        if (node == null) return; 
        switch (node.getNodeType()) {
            case MONSTER, ELITE, BOSS -> {
                CombatView combat = new CombatView(engine, () -> showMapScreen());
                scene.setRoot(combat.getRoot());
            }
            case CAMPFIRE -> {
                CampfireView campfire = new CampfireView(engine, () -> showMapScreen());
                scene.setRoot(campfire.getRoot());
            }
            case SHOP -> {
                ShopView shop = new ShopView(engine, () -> showMapScreen());
                scene.setRoot(shop.getRoot());
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
