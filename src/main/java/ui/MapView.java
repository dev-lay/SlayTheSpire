package ui;

import engine.GameEngine;
import map.NodeType;
import map.SpireMapNode;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.FillRule;
import javafx.scene.shape.Line;
import javafx.scene.shape.SVGPath;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MapView {
    private static final double MAP_WIDTH = 900;
    private static final double MAP_HEIGHT = 650;
    private static final double NODE_SIZE = 56;
    private static final double BOSS_SIZE = 78;
    private static final double[][] X_POSITIONS = {
        {240, 465, 670},
        {320, 555, 745},
        {175, 420, 665},
        {285, 555, 750},
        {225, 480, 690}
    };
    private static final double[][] Y_OFFSETS = {
        {0, -15, 10},
        {-12, 12, -5},
        {15, -10, 8},
        {-8, 15, -12},
        {10, -12, 5}
    };

    private final GameEngine engine;
    private final Runnable onNodeSelected;

    private final StackPane root;
    private final Pane mapPane;

    private final Map<SpireMapNode, Button> nodeButtons = new HashMap<>();
    private final List<Animation> animations = new ArrayList<>();

    public MapView(GameEngine engine, Runnable onNodeSelected) {
        this.engine = engine;
        this.onNodeSelected = onNodeSelected;
        

        mapPane = new Pane();
        mapPane.setMinSize(MAP_WIDTH, MAP_HEIGHT);
        mapPane.setPrefSize(MAP_WIDTH, MAP_HEIGHT);
        mapPane.setMaxSize(MAP_WIDTH, MAP_HEIGHT);
        mapPane.getStyleClass().add("map-pane");
        root = new StackPane(mapPane);
        root.getStyleClass().add("map-background");
        root.getStylesheets().add(
            getClass().getResource("/map.css").toExternalForm()
        );

        refresh();
    }

    public Parent getRoot() {
        return root;
    }

    public void refresh() {
        animations.forEach(Animation::stop);
        animations.clear();
        mapPane.getChildren().clear();
        nodeButtons.clear();

        List<SpireMapNode> map = engine.getMap();
        Map<SpireMapNode, double[]> positions = new HashMap<>();
        for (SpireMapNode node : map) {
            positions.put(node, getPosition(node));
        }
        for (SpireMapNode node : map) {

            double[] start = positions.get(node);

            for (SpireMapNode next : node.getNextFloorNodes()) {

                double[] end = positions.get(next);

                if (end == null) continue;

                boolean active = node.isVisited()
                        && (next.isVisited()
                            || engine.getAvailableNodes().contains(next));

                mapPane.getChildren().add(
                        createPath(start, end, 4, "map-path-shadow"));
                mapPane.getChildren().add(
                        createPath(start, end, 0,
                                active ? "map-path-active" : "map-path"));
            }
        }

        for (SpireMapNode node : map) {

            double[] position = positions.get(node);
            double size = node.getNodeType() == NodeType.BOSS
                    ? BOSS_SIZE : NODE_SIZE;

            Ellipse shadow = new Ellipse(
                    position[0], position[1] + size / 2 + 7,
                    size * 0.52, size * 0.17);
            shadow.getStyleClass().add("node-shadow");
            shadow.setMouseTransparent(true);
            mapPane.getChildren().add(shadow);

            Button button = createNodeButton(node);
            button.setPrefSize(size, size);
            button.setMinSize(size, size);
            button.setMaxSize(size, size);
            button.setLayoutX(position[0] - size / 2);
            button.setLayoutY(position[1] - size / 2);

            if (button.isDisabled()) {
                Circle backing = new Circle(
                        position[0], position[1], size / 2 - 0.5);
                backing.getStyleClass().add("node-backing");
                mapPane.getChildren().add(backing);
            } else {
                mapPane.getChildren().add(createHalo(position, size / 2 + 7));
            }

            nodeButtons.put(node, button);
            mapPane.getChildren().add(button);
        }
    }

    private Line createPath(double[] start, double[] end,
                            double drop, String styleClass) {
        Line path = new Line(
                start[0], start[1] + drop,
                end[0], end[1] + drop);
        path.getStyleClass().add(styleClass);
        path.setMouseTransparent(true);
        return path;
    }
    private Circle createHalo(double[] position, double radius) {
        Circle halo = new Circle(position[0], position[1], radius);
        halo.getStyleClass().add("node-halo");
        halo.setMouseTransparent(true);

        ScaleTransition grow =
                new ScaleTransition(Duration.seconds(1.3), halo);
        grow.setFromX(0.95);
        grow.setFromY(0.95);
        grow.setToX(1.3);
        grow.setToY(1.3);

        FadeTransition fade =
                new FadeTransition(Duration.seconds(1.3), halo);
        fade.setFromValue(0.9);
        fade.setToValue(0);

        ParallelTransition pulse = new ParallelTransition(grow, fade);
        pulse.setCycleCount(Animation.INDEFINITE);
        pulse.play();
        animations.add(pulse);

        return halo;
    }

    private double[] getPosition(SpireMapNode node) {

        if (node.getNodeType() == NodeType.BOSS) {
            return new double[]{ MAP_WIDTH / 2, 54 };
        }

        int floor = node.getFloor();
        int lane = node.getPosition();

        double x = X_POSITIONS[floor][lane];
        double y = MAP_HEIGHT - 90 - (floor * 105)
                + Y_OFFSETS[floor][lane];

        return new double[]{x, y};
    }

    private Button createNodeButton(SpireMapNode node) {

        Button button = new Button();
        button.setGraphic(createIcon(node.getNodeType()));
        button.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        button.setAccessibleText(node.getNodeType().name());

        button.getStyleClass().addAll(
                "map-node",
                getNodeStyleClass(node.getNodeType())
        );

        if (node.isVisited()) {
            button.getStyleClass().add("visited-node");
        }

        boolean available = engine.getAvailableNodes().contains(node);
        boolean combatInProgress = engine.getCurrentEnemy() != null;

        button.setDisable(!available || combatInProgress);

        button.setOnAction(event -> {

            engine.moveToNode(node);

            onNodeSelected.run();

            if (engine.getCurrentEnemy() == null) {
                refresh();
            }
        });

        return button;
    }

    private Group createIcon(NodeType type) {

        Group icon = switch (type) {
            case MONSTER -> {
                String sword = "M12 0 L14.2 3.5 V15 H17.5 V17.5 H13.2 V22 "
                        + "H10.8 V17.5 H6.5 V15 H9.8 V3.5 Z";
                SVGPath left = shape(sword);
                SVGPath right = shape(sword);
                left.setRotate(-45);
                right.setRotate(45);
                yield new Group(left, right);
            }
            case ELITE -> new Group(shape(
                    "M12 2 C6.5 2 3 5.8 3 10.5 C3 13.5 4.5 15.6 7 16.8 V21.5 "
                  + "H9.3 V19 H10.8 V21.5 H13.2 V19 H14.7 V21.5 H17 V16.8 "
                  + "C19.5 15.6 21 13.5 21 10.5 C21 5.8 17.5 2 12 2 Z "
                  + "M6 11 a2.6 2.6 0 1 0 5.2 0 a2.6 2.6 0 1 0 -5.2 0 Z "
                  + "M12.8 11 a2.6 2.6 0 1 0 5.2 0 a2.6 2.6 0 1 0 -5.2 0 Z "
                  + "M12 13.5 L10.6 16.5 H13.4 Z"));
            case CAMPFIRE -> new Group(shape(
                    "M12 1 C13 6 19.5 8 19.5 15 C19.5 19.8 16.2 22.5 12 22.5 "
                  + "C7.8 22.5 4.5 19.8 4.5 15 C4.5 11 7.5 9 8 5.5 "
                  + "C10.5 7.5 10.8 10 10.5 11.5 C13 9.5 13.2 5 12 1 Z "
                  + "M12 13 C10 15.5 9 16.8 9 18.5 C9 20.3 10.3 21 12 21 "
                  + "C13.7 21 15 20.3 15 18.5 C15 16.8 13.8 15.2 12 13 Z"));
            case SHOP -> new Group(shape(
                    "M7.5 2 H16.5 L14.3 6 H9.7 Z M9.5 7.5 H14.5 "
                  + "C18.5 10 21.5 13.5 21.5 17.3 C21.5 21 18 22.5 12 22.5 "
                  + "C6 22.5 2.5 21 2.5 17.3 C2.5 13.5 5.5 10 9.5 7.5 Z"));
            case BOSS -> new Group(shape(
                    "M2 6 L7 11 L12 2 L17 11 L22 6 L20 17.5 H4 Z "
                  + "M4 19 H20 V22 H4 Z"));
        };

        double scale = type == NodeType.BOSS ? 1.7 : 1.15;
        icon.setScaleX(scale);
        icon.setScaleY(scale);
        icon.getStyleClass().add("node-icon");
        return icon;
    }

    private SVGPath shape(String data) {
        SVGPath path = new SVGPath();
        path.setContent(data);
        path.setFillRule(FillRule.EVEN_ODD);
        path.getStyleClass().add("node-icon-shape");
        return path;
    }

    private String getNodeStyleClass(NodeType type) {

        return switch (type) {
            case MONSTER -> "monster-node";
            case ELITE -> "elite-node";
            case CAMPFIRE -> "campfire-node";
            case SHOP -> "shop-node";
            case BOSS -> "boss-node";
        };
    }
}
