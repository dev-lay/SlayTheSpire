package engine;

import map.BossNode;
import map.CampfireNode;
import map.EliteNode;
import map.MonsterNode;
import map.NodeType;
import map.ShopNode;
import map.SpireMapNode;
import java.util.ArrayList;
import java.util.List;

class MapGenerator {

    private static final int FLOORS = 5;
    private static final int LANES = 3;
    private static final int MIDDLE_LANE = 1;

    private static final NodeType[] FLAT_NODES = {
            NodeType.MONSTER, NodeType.MONSTER, NodeType.MONSTER,
            NodeType.MONSTER, NodeType.ELITE, NodeType.MONSTER,
            NodeType.SHOP, NodeType.MONSTER, NodeType.ELITE,
            NodeType.MONSTER, NodeType.ELITE, NodeType.SHOP,
            NodeType.CAMPFIRE, NodeType.CAMPFIRE, NodeType.CAMPFIRE
    };

    private final List<SpireMapNode> map = new ArrayList<>();

    MapGenerator() {
        createNodes();
        connectFloors();
        addBoss();
    }

    private void createNodes() {
        for (int i = 0; i < FLAT_NODES.length; i++) {
            map.add(createNode(FLAT_NODES[i], i / LANES, i % LANES));
        }
    }

    private void connectFloors() {
        for (int floor = 0; floor < FLOORS - 1; floor++) {
            for (int lane = 0; lane < LANES; lane++) {
                nodeAt(floor, lane).addNextFloorNode(nodeAt(floor + 1, lane));
            }
            addBranches(floor);
        }
    }

    private void addBranches(int floor) {
        for (int side = 0; side < LANES; side += 2) {
            if (floor % 2 == 0) {
                nodeAt(floor, side).addNextFloorNode(nodeAt(floor + 1, MIDDLE_LANE));
            } else {
                nodeAt(floor, MIDDLE_LANE).addNextFloorNode(nodeAt(floor + 1, side));
            }
        }
    }

    private void addBoss() {
        BossNode boss = new BossNode(FLOORS, 0);
        for (int lane = 0; lane < LANES; lane++) {
            nodeAt(FLOORS - 1, lane).addNextFloorNode(boss);
        }
        map.add(boss);
    }

    private SpireMapNode nodeAt(int floor, int lane) {
        return map.get(floor * LANES + lane);
    }

    private SpireMapNode createNode(NodeType type, int floor, int lane) {
        return switch (type) {
            case MONSTER -> new MonsterNode(floor, lane);
            case ELITE -> new EliteNode(floor, lane);
            case SHOP -> new ShopNode(floor, lane);
            case CAMPFIRE -> new CampfireNode(floor, lane);
            case BOSS -> throw new IllegalArgumentException("The boss is created separately.");
        };
    }

    public List<SpireMapNode> getMap() {
        return map;
    }
}