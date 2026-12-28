package persistence;

import entities.Player;
import map.SpireMapNode;
import java.util.ArrayList;
import java.util.List;

public class SaveManager {

    public void saveRun(Player player, SpireMapNode currentNode) {
        // TODO: write to file (real version later)
    }

    public Player loadRun() {
        // TODO: read from file. null = "no save found"
        return null;
    }

    public void appendRunHistory(String summary) {
        // TODO
    }

    public void saveUnlockedCards(List<String> cardNames) {
        // TODO
    }

    public List<String> loadUnlockedCards() {
        // TODO
        return new ArrayList<>();
    }
}