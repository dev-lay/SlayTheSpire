package persistence;

import cards.*;
import entities.Player;
import map.SpireMapNode;
import relics.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SaveManager {
    private static final Path DIR = Path.of("saves");
    private static final Path RUN_FILE = DIR.resolve("run.txt");
    private static final Path HISTORY_FILE = DIR.resolve("history.txt");
    private static final Path UNLOCKED_FILE = DIR.resolve("unlocked.txt");

    public SaveManager() {
        try {
            Files.createDirectories(DIR);
        } catch (IOException e) {
            System.out.println("Could not create saves folder: " + e.getMessage());
        }
    }

    public void saveRun(Player player, SpireMapNode currentNode) {
        List<String> lines = new ArrayList<>();
        lines.add("name=" + player.getName());
        lines.add("hp=" + player.getHp());
        lines.add("maxHp=" + player.getMaxHp());
        lines.add("gold=" + player.getGold());
        lines.add("floor=" + (currentNode == null ? -1 : currentNode.getFloor()));
        lines.add("position=" + (currentNode == null ? -1 : currentNode.getPosition()));

        List<String> cardNames = new ArrayList<>();
        for (Card c : player.getDeck()) {
            cardNames.add(c.getClass().getSimpleName() + (c.isUpgraded() ? "+" : ""));
        }
        lines.add("cards=" + String.join(",", cardNames));

        List<String> relicNames = new ArrayList<>();
        for (Relic r : player.getRelics()) {
            relicNames.add(r.getClass().getSimpleName());
        }
        lines.add("relics=" + String.join(",", relicNames));

        try {
            Files.write(RUN_FILE, lines);
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    public boolean hasSave() {
        return Files.exists(RUN_FILE);
    }

    public void deleteSave() {
        try {
            Files.deleteIfExists(RUN_FILE);
        } catch (IOException e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }

    public Player loadRun() {
        Map<String, String> data = readRunFile();
        if (data == null) return null;

        Player p = new Player(data.get("name"), Integer.parseInt(data.get("maxHp")));
        p.takeDamage(p.getMaxHp() - Integer.parseInt(data.get("hp")));
        p.setGold(Integer.parseInt(data.get("gold")));

        for (String name : splitList(data.get("cards"))) {
            Card card = createCard(name.replace("+", ""));
            if (name.endsWith("+")) card.upgrade();
            p.addCard(card);
        }
        for (String name : splitList(data.get("relics"))) {
            p.addRelic(createRelic(name));
        }
        return p;
    }

    public int[] loadSavedPosition() {
        Map<String, String> data = readRunFile();
        if (data == null) return null;
        int floor = Integer.parseInt(data.get("floor"));
        int position = Integer.parseInt(data.get("position"));
        if (floor < 0) return null;
        return new int[]{floor, position};
    }

    public void appendRunHistory(String summary) {
        try {
            Files.writeString(HISTORY_FILE, summary + System.lineSeparator(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("History error: " + e.getMessage());
        }
    }

    public void saveUnlockedCards(List<String> cardNames) {
        try {
            Files.write(UNLOCKED_FILE, cardNames);
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    public List<String> loadUnlockedCards() {
        List<String> result = new ArrayList<>();
        if (!Files.exists(UNLOCKED_FILE)) return result;
        try {
            for (String line : Files.readAllLines(UNLOCKED_FILE)) {
                if (!line.isBlank()) result.add(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Load error: " + e.getMessage());
        }
        return result;
    }

    private Map<String, String> readRunFile() {
        if (!Files.exists(RUN_FILE)) return null;
        try {
            Map<String, String> data = new HashMap<>();
            for (String line : Files.readAllLines(RUN_FILE)) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    data.put(parts[0], parts[1]);
                }
            }
            return data;
        } catch (IOException e) {
            System.out.println("Load error: " + e.getMessage());
            return null;
        }
    }

    private List<String> splitList(String value) {
        List<String> result = new ArrayList<>();
        if (value == null || value.isBlank()) return result;
        for (String s : value.split(",")) {
            result.add(s.trim());
        }
        return result;
    }

    private Card createCard(String name) {
        return switch (name) {
            case "Strike" -> new Strike();
            case "Defend" -> new Defend();
            case "ShrugItOff" -> new ShrugItOff();
            case "HeavyBlade" -> new HeavyBlade();
            case "DemonForm" -> new DemonForm();
            default -> throw new IllegalArgumentException("Unknown card in save: " + name);
        };
    }

    private Relic createRelic(String name) {
        return switch (name) {
            case "BurningBlood" -> new BurningBlood();
            case "Vajra" -> new Vajra();
            case "Anchor" -> new Anchor();
            default -> throw new IllegalArgumentException("Unknown relic in save: " + name);
        };
    }
}