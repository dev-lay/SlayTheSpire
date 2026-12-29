package engine;

import cards.*;
import deck.DeckManager;
import entities.*;
import java.util.ArrayList;
import java.util.List;
import map.CombatNode;
import map.NodeType;
import map.SpireMapNode;
import persistence.SaveManager;
import relics.BurningBlood;
import relics.Relic;

public class GameEngine {
    private static final int HAND_SIZE = 5;
    private static final int STARTING_HP = 80;

    private Player player;
    private DeckManager deckManager;
    private List<SpireMapNode> map;
    private SaveManager saveManager;
    private SpireMapNode currentNode;
    private Enemy currentEnemy;
    private boolean victory;
    private boolean nodeUsed;

    public GameEngine() {
        saveManager = new SaveManager();
    }

    // ---------- run setup ----------

    public void startNewRun(String playerName) {
        String name = (playerName == null || playerName.isBlank()) ? "Hero" : playerName.trim();
        player = new Player(name, STARTING_HP);
        map = new MapGenerator().getMap();
        deckManager = new DeckManager();
        player.setGold(99);
        player.addRelic(new BurningBlood());
        player.addCard(new ShrugItOff());
        for (int i = 0; i < 4; i++) {
            player.addCard(new Strike());
            player.addCard(new Defend());
        }
        currentNode = null;
        currentEnemy = null;
        victory = false;
        nodeUsed = false;
    }

    // ---------- getters ----------

    public Player getPlayer() { return player; }
    public SpireMapNode getCurrentNode() { return currentNode; }
    public Enemy getCurrentEnemy() { return currentEnemy; }
    public List<SpireMapNode> getMap() { return map; }
    public boolean isInCombat() { return currentEnemy != null; }

    public List<Card> getHand() {
        return new ArrayList<>(deckManager.getHandPile());
    }

    // ---------- map ----------

    public List<SpireMapNode> getAvailableNodes() {
        if (currentNode == null) {
            List<SpireMapNode> first = new ArrayList<>();
            for (SpireMapNode n : map) {
                if (n.getFloor() == 0) first.add(n);
            }
            return first;
        }
        return currentNode.getNextFloorNodes();
    }

    public void moveToNode(SpireMapNode node) {
        if (isGameOver()) throw new IllegalStateException("Run is over.");
        if (currentEnemy != null) throw new IllegalStateException("Finish the fight first.");
        if (!getAvailableNodes().contains(node)) throw new IllegalArgumentException("Node not reachable.");

        currentNode = node;
        nodeUsed = false;
        node.markVisited();
        if (node instanceof CombatNode) {
            startCombat((CombatNode) node);
        }
    }

    // ---------- combat ----------

    private void startCombat(CombatNode node) {
        List<Enemy> enemies = node.getEnemies();
        if (enemies == null || enemies.isEmpty()) {
            throw new IllegalStateException("Combat node has no enemy");
        }
        currentEnemy = enemies.get(0);
        deckManager.startCombat(player.getDeck());
        for (Relic r : player.getRelics()) {
            r.onCombatStart(player);
        }
        startPlayerTurn();
    }

    private void startPlayerTurn() {
        if (currentEnemy == null || player.isDead()) return;
        player.resetBlock();
        player.resetEnergy();
        currentEnemy.chooseIntent();
        deckManager.triggerTurnStart(player);
        deckManager.drawCards(HAND_SIZE);
    }

    public boolean playCard(Card c, Enemy e) {
        if (currentEnemy == null) return false;
        if (!deckManager.getHandPile().contains(c)) return false;
        if (player.getEnergy() < c.getEnergyCost()) return false;

        player.spendEnergy(c.getEnergyCost());
        c.applyEffect(player, currentEnemy);
        deckManager.playFromHand(c);

        if (currentEnemy.isDead()) endCombat(true);
        return true;
    }

    public void endTurn() {
        if (currentEnemy == null) return;
        deckManager.discardHand();
        runEnemyTurn();
        if (player.isDead()) {
            endCombat(false);
            return;
        }
        startPlayerTurn();
    }

    public void runEnemyTurn() {
        if (currentEnemy == null || currentEnemy.isDead()) return;
        currentEnemy.resetBlock();
        currentEnemy.executeIntent(player);
    }

    private void endCombat(boolean won) {
        if (won && !player.isDead()) {
            CombatNode node = (CombatNode) currentNode;
            player.setGold(player.getGold() + node.getGold());
            for (Relic r : player.getRelics()) {
                r.onCombatWin(player);
            }
            if (node.getNodeType() == NodeType.BOSS) victory = true;
        }
        player.addStatus("Strength", -player.getStatusStacks("Strength"));
        currentEnemy = null;

        if (isGameOver()) {
            saveManager.appendRunHistory(player.getName() + " - "
                    + (victory ? "Victory" : "Defeat")
                    + " - floor " + currentNode.getFloor());
            saveManager.deleteSave();
        }
    }

    // ---------- run state ----------

    public boolean isGameOver() { return victory || player.isDead(); }
    public boolean isVictory() { return victory; }

    // ---------- shop and campfire ----------

    public boolean buyCard(Card card, int price) {
        if (currentNode == null || currentNode.getNodeType() != NodeType.SHOP) return false;
        if (player.getGold() < price) return false;
        player.setGold(player.getGold() - price);
        player.addCard(card);
        return true;
    }

    public boolean rest() {
        if (currentNode == null || currentNode.getNodeType() != NodeType.CAMPFIRE) return false;
        if (nodeUsed) return false;
        player.heal(player.getMaxHp() * 30 / 100);
        nodeUsed = true;
        return true;
    }
   public boolean upgradeCard(Card card) {
    if (player == null || currentNode == null
            || currentNode.getNodeType() != NodeType.CAMPFIRE
            || isInCombat() || nodeUsed) return false;
    if (!player.getDeck().contains(card)) return false;
    if (card.isUpgraded()) return false; 
    card.upgrade();
    nodeUsed = true;
    return true;
}

    // ---------- save and load ----------

    public boolean hasSave() {
        return saveManager.hasSave();
    }

    public boolean saveGame() {
        if (player == null || isInCombat() || isGameOver()) return false;
        saveManager.saveRun(player, currentNode);
        return true;
    }

    public boolean loadGame() {
        Player loaded = saveManager.loadRun();
        if (loaded == null) return false;

        player = loaded;
        map = new MapGenerator().getMap();
        deckManager = new DeckManager();
        currentEnemy = null;
        victory = false;
        currentNode = null;
        nodeUsed = false;

        int[] pos = saveManager.loadSavedPosition();
        if (pos != null) {
            for (SpireMapNode n : map) {
                if (n.getFloor() == pos[0] && n.getPosition() == pos[1]) {
                    currentNode = n;
                    n.markVisited();
                }
            }
        }
        return true;
    }
}