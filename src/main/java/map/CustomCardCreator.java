package map;
import cards.Card;
import cards.Defend;
import cards.DemonForm;
import cards.HeavyBlade;
import cards.ShrugItOff;
import cards.Strike;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class CustomCardCreator {

    /** Reads an XML file and creates the card written in it. */
    public Card loadCard(String path) {
        Properties data = new Properties();
        try (InputStream in = Files.newInputStream(Path.of(path))) {
            data.loadFromXML(in);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        String cardName = data.getProperty("card", "");
        return switch (cardName) {
            case "Strike" -> new Strike();
            case "Defend" -> new Defend();
            case "HeavyBlade" -> new HeavyBlade();
            case "ShrugItOff" -> new ShrugItOff();
            case "DemonForm" -> new DemonForm();
            default -> throw new IllegalArgumentException("Unknown card: " + cardName);
        };
    }

    /** Writes the kind of card in an XML file. */
    public void saveCard(Card card, String path) {
        Properties data = new Properties();
        data.setProperty("card", card.getClass().getSimpleName());
        try (OutputStream out = Files.newOutputStream(Path.of(path))) {
            data.storeToXML(out, "Card");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
