package ui;

import entities.Enemy;
import javafx.scene.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;

final class Icons {

    private static Group icon(String path, String color, double scale) {
        SVGPath s = new SVGPath();
        s.setContent(path);
        s.setFill(Color.web(color));
        s.setFillRule(FillRule.EVEN_ODD);
        s.setStroke(Color.web("#140b10"));
        s.setStrokeWidth(0.7);
        s.setScaleX(scale);
        s.setScaleY(scale);
        // the outer Group makes the layout respect the scaled size
        return new Group(new Group(s));
    }

    static Group enemy(Enemy e) {
        return switch (e.getClass().getSimpleName()) {
            case "JawWorm" -> icon("M3 20 C2 13 6 12 9 15 C11 17 12 16 11 12 C10 6 14 2 18 3 C22 4 23 9 21 12 L17 10 L18 13 L14 11 C16 18 13 22 8 22 C5 22 3.5 21 3 20 Z M16 5.5 a1.4 1.4 0 1 0 .1 0 Z", "#c98a5a", 4);
            case "Cultist" -> icon("M12 1 C6 4 5 10 5 14 L2 23 H22 L19 14 C19 10 18 4 12 1 Z M12 7 C9 8 8 11 8.5 14 H15.5 C16 11 15 8 12 7 Z M10 11 h1.5 v1.5 h-1.5 Z M12.5 11 h1.5 v1.5 h-1.5 Z", "#6f7fd0", 4);
            case "RedLouse" -> icon("M12 6 C6 6 3 10 3 14 C3 18 7 20 12 20 C17 20 21 18 21 14 C21 10 18 6 12 6 Z M8 12 a1.5 1.5 0 1 0 .1 0 Z M16 12 a1.5 1.5 0 1 0 .1 0 Z M6 7 L3 2 L9 6 Z M18 7 L21 2 L15 6 Z M5 19 L3 23 L8 20 Z M19 19 L21 23 L16 20 Z", "#d6524a", 4);
            case "GremlinNob" -> icon("M1 2 L8 7 H16 L23 2 L20 12 C20 18 17 22 12 22 C7 22 4 18 4 12 Z M7 11 L11 13 L7.5 14 Z M17 11 L13 13 L16.5 14 Z M8 17 H16 L14.5 19.5 L13 17.8 L12 19.5 L11 17.8 L9.5 19.5 Z", "#7fa651", 4);
            default -> icon("M7 2 H17 L19 7 L23 9 V17 L19 18 V23 H14 V18 H10 V23 H5 V18 L1 17 V9 L5 7 Z M8 6 H16 V9 H8 Z M12 11 L15 14 L12 17 L9 14 Z", "#9aa3b5", 5); // boss
        };
    }

    static Group intent(String type) {
        return switch (type) {
            case "ATTACK" -> icon("M20 2 L22 4 L11 16 L13 18 L11.5 19.5 L9 17 L5 22 L2 19 L7 15 L4.5 12.5 L6 11 L8 13 Z", "#ff7a66", 1.3);
            case "DEFEND" -> icon("M12 2 L21 5 C21 14 18 19 12 22 C6 19 3 14 3 5 Z", "#7fc4ff", 1.3);
            case "BUFF"   -> icon("M12 2 L21 12 H16 V22 H8 V12 H3 Z", "#8ee08a", 1.3);
            default       -> icon("M12 22 L3 12 H8 V2 H16 V12 H21 Z", "#c58cff", 1.3); // debuff
        };
    }

    static ImageCursor cursor() {
        Polygon blade = new Polygon(2,2, 20,11, 24,20, 20,24, 11,20);
        Polygon grip = new Polygon(23,27, 27,23, 33,29, 29,33);
        Polygon guard = new Polygon(17,28, 28,17, 31,20, 20,31);
        blade.setFill(Color.web("#e9edf5"));
        grip.setFill(Color.web("#8d353f"));
        guard.setFill(Color.web("#e8b95d"));
        for (Shape s : new Shape[]{blade, grip, guard}) {
            s.setStroke(Color.web("#140b10"));
            s.setStrokeWidth(2);
            s.setStrokeLineJoin(StrokeLineJoin.ROUND);
        }
        SnapshotParameters params = new SnapshotParameters();
        params.setFill(Color.TRANSPARENT);
        Group g = new Group(new Rectangle(36, 36, Color.TRANSPARENT),
                blade, grip, guard);
        return new ImageCursor(g.snapshot(params, null), 2, 2);
    }
}