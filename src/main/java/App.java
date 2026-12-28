import engine.GameEngine;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import map.SpireMapNode;
import ui.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class App extends Application {
    private Stage stage;
    private Scene scene;
    private final GameEngine engine = new GameEngine();
    private MediaPlayer music; 

private void startMusic() {
    var file = getClass().getResource("/music.mp3");
    if (file == null) return; // no file, no music
    music = new MediaPlayer(new Media(file.toExternalForm()));
    music.setCycleCount(MediaPlayer.INDEFINITE);
    music.setVolume(0.4);
    music.play();
}
    @Override
    public void start(Stage stage) {
        this.stage = stage;
        showMainMenu();
        startMusic();
        stage.setTitle("Slay the Spire");
        stage.show();
    }

    public void showMainMenu() {
        MainMenuView menu = new MainMenuView(engine, () -> showMapScreen());
        scene = new Scene(menu.getRoot(), 960, 700);
        scene.setCursor(UiKit.cursor());
        stage.setScene(scene);
    }

    public void showMapScreen() {
        MapView map = new MapView(engine, () -> enterNode());
        scene.setRoot(map.getRoot());
    }

    public void enterNode() {
        SpireMapNode node = engine.getCurrentNode();
        if (node == null) return;
        switch (node.getNodeType()) {
            case MONSTER, ELITE, BOSS -> startFight();
            case CAMPFIRE -> {
                CampfireView campfire = new CampfireView(engine, () -> showMapScreen());
                showWithLink(campfire.getRoot(), "Map", () -> showMapScreen());
            }
            case SHOP -> {
                ShopView shop = new ShopView(engine, () -> showMapScreen());
                showWithLink(shop.getRoot(), "Map", () -> showMapScreen());
            }
        }
    }

    private void startFight() {
        var p = engine.getPlayer();
        int gold = p.getGold();
        int hp = p.getHp();
        int cards = p.getDeck().size();
        int relics = p.getRelics().size();

        showCombat(new CombatView(engine,
                () -> afterCombat(gold, hp, cards, relics)));
    }
   
    private void showCombat(CombatView combat) {
        showWithLink(combat.getRoot(), "Map", () -> {
            MapView map = new MapView(engine, () -> {});
            showWithLink(map.getRoot(), "Back to fight",
                    () -> showCombat(combat));
        });
    }

    private void afterCombat(int gold, int hp, int cards, int relics) {
        // Beating the boss ends the game
        if (engine.isVictory()) {
            scene.setRoot(new VictoryView(engine, () -> showMainMenu()).getRoot());
            return;
        }

        // Any other fight, won or lost
        Runnable next = engine.getPlayer().isDead()
                ? () -> showMainMenu()
                : () -> showMapScreen();
        scene.setRoot(new ResultView(engine, gold, hp, cards, relics, next).getRoot());
    }

    private void showWithLink(Parent view, String text, Runnable action) {
        Button link = new Button(text);
        link.getStyleClass().add("map-link");
        link.setOnAction(e -> action.run());

        StackPane page = new StackPane(view, link);
        page.getStylesheets().add(
                getClass().getResource("/game.css").toExternalForm());
        StackPane.setAlignment(link, Pos.TOP_RIGHT);
        StackPane.setMargin(link, new Insets(20));

        scene.setRoot(page);
    }

    public static void main(String[] args) {
        launch(args);
    }
}