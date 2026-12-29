package ui;

import cards.Card;
import entities.*;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public final class UiKit {
    static int hp(Player p)          { return p.getHp(); }
    static int maxHp(Player p)       { return p.getMaxHp(); }
    static int block(Player p)       { return p.getBlock(); }
    static String name(Enemy e)      { return e.getName(); }
    static int hp(Enemy e)           { return e.getHp(); }
    static int maxHp(Enemy e)        { return e.getMaxHp(); }
    static int block(Enemy e)        { return e.getBlock(); }
    static String intent(Enemy e)    { return String.valueOf(e.getIntent()); }
    static String name(Card c)       { return c.getName(); }
    static String text(Card c)       { return c.getType()+ " • " +c.getDescription(); }
    public static javafx.scene.Cursor cursor() { return Icons.cursor(); }

    static Label label(String text, String style) {
        Label l = new Label(text);
        l.getStyleClass().add(style);
        return l;
    }

    static Button button(String text, Runnable action) {
        Button b = new Button(text);
        b.getStyleClass().add("action-button");
        b.setOnAction(e -> action.run());
        return b;
    }

    static VBox fighter(String name, int hp, int max, int block) {
        ProgressBar bar = new ProgressBar((double) hp / max);
        bar.getStyleClass().add("hp-bar");
        bar.setPrefWidth(220);
        VBox box = new VBox(10,
                label(name, "heading"),
                bar,
                label("HP " + hp + " / " + max, "info"),
                label("Block " + block, "block"));
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("panel");
        return box;
    }

    static Button card(Card c, String footer) {
        Label desc = label(text(c), "info");
        desc.setWrapText(true);
        desc.setMaxWidth(115);

        VBox face = new VBox(12,
                label(String.valueOf(c.getEnergyCost()), "cost"),
                label(name(c), "card-name"),
                desc,
                label(footer, "price"));
        face.setAlignment(Pos.TOP_CENTER);

        Button b = new Button();
        b.setGraphic(face);
        b.getStyleClass().add("game-card");
        b.setPrefSize(140, 200);
        b.setMinSize(140, 200);
        return b;
    }

    static void style(Region root) {
        root.getStyleClass().add("screen");
        root.getStylesheets().add(
                UiKit.class.getResource("/game.css").toExternalForm());
    }
}