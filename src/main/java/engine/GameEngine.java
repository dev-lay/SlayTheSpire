package engine;

import cards.*;
import deck.DeckManager;
import entities.*;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import map.CombatNode;
import map.NodeType;
import map.SpireMapNode;
import persistence.SaveManager;
import boss.Guardian;
import enemies.GremlinNob;
import relics.*;

public class GameEngine {
    private static final int HAND_SIZE = 5;
    private static final int STARTING_HP = 80;

    private final SaveManager saveManager = new SaveManager();
    private final Random random = new Random();

    private Player player;
    private DeckManager deckManager;
    private List<SpireMapNode> map;
    private SpireMapNode currentNode;
    private Enemy currentEnemy;
    private boolean victory;
    private boolean nodeUsed;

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
        persist();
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
        if (node instanceof CombatNode combat) {
            startCombat(combat);
        } else {
            persist();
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
        for (Card c : player.getDeck()) {
            if (c instanceof DemonForm form) form.reset();
        }
        startPlayerTurn();
        
        for (Relic r : player.getRelics()) {
            r.onCombatStart(player);
        }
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
        if (c.getType() == CardType.SKILL && currentEnemy instanceof GremlinNob nob) {
            nob.onSkillPlayed();
        }
        if (c.getType() == CardType.ATTACK && currentEnemy instanceof Guardian guardian) {
            guardian.onAttacked(player); // Thorns
        }

        if (player.isDead()) endCombat(false);
        else if (currentEnemy.isDead()) endCombat(true);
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
        if (won) {
            CombatNode node = (CombatNode) currentNode;
            player.setGold(player.getGold() + node.getGold());
            for (Relic r : player.getRelics()) {
                r.onCombatWin(player);
            }
            if (node.getNodeType() == NodeType.BOSS) victory = true;
            else giveRewards(node.getNodeType());
        }
        player.addStatus("Strength", -player.getStatusStacks("Strength"));
        currentEnemy = null;

        if (isGameOver()) {
            saveManager.appendRunHistory(player.getName() + " - "
                    + (victory ? "Victory" : "Defeat")
                    + " - floor " + currentNode.getFloor());
            saveManager.deleteSave();
        } else {
            persist();
        }
    }

    // every win gives a card, elites also give a relic
    private void giveRewards(NodeType type) {
        Card[] cards = { new Strike(), new Defend(), new ShrugItOff(),
                         new HeavyBlade(), new DemonForm() };
        player.addCard(cards[random.nextInt(cards.length)]);

        if (type == NodeType.ELITE) {
            for (Relic relic : new Relic[]{ new Vajra(), new Anchor() }) {
                boolean owned = player.getRelics().stream()
                        .anyMatch(r -> r.getClass() == relic.getClass());
                if (!owned) {
                    player.addRelic(relic);
                    break;
                }
            }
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
        persist();
        return true;
    }

    public boolean rest() {
        if (currentNode == null || currentNode.getNodeType() != NodeType.CAMPFIRE) return false;
        if (nodeUsed) return false;
        player.heal(player.getMaxHp() * 30 / 100);
        nodeUsed = true;
        persist();
        return true;
    }

    public boolean upgradeCard(Card card) {
        if (player == null || currentNode == null
                || currentNode.getNodeType() != NodeType.CAMPFIRE
                || isInCombat() || nodeUsed) return false;
        if (!player.getDeck().contains(card) || card.isUpgraded()) return false;
        card.upgrade();
        nodeUsed = true;
        persist();
        return true;
    }

    // ---------- save and load ----------

    private void persist() {
        saveManager.saveRun(player, currentNode);
        Set<String> unlocked = new LinkedHashSet<>(saveManager.loadUnlockedCards());
        for (Card c : player.getDeck()) {
            unlocked.add(c.getClass().getSimpleName());
        }
        saveManager.saveUnlockedCards(new ArrayList<>(unlocked));
    }

    public boolean hasSave() {
        return saveManager.hasSave();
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
        nodeUsed = true; 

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