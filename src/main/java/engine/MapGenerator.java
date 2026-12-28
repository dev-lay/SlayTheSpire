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

    private static final NodeType[] FLAT_NODES = {
            NodeType.MONSTER,NodeType.MONSTER,NodeType.MONSTER,
            NodeType.MONSTER,NodeType.ELITE,NodeType.MONSTER,
            NodeType.SHOP,NodeType.MONSTER,NodeType.ELITE,
            NodeType.MONSTER,NodeType.ELITE,NodeType.SHOP,
            NodeType.CAMPFIRE,NodeType.CAMPFIRE,NodeType.CAMPFIRE
    };

    private final List<SpireMapNode> map;

    MapGenerator() {
        map = new ArrayList<>();
        for (int i = 0; i < FLAT_NODES.length; i++) {
            int floor = i / LANES;
            int lane = i % LANES;

            SpireMapNode node = createNode(
                    FLAT_NODES[i],
                    floor,
                    lane
            );

            map.add(node);
        }
        for (int i = 0; i < (FLOORS - 1) * LANES; i++) {
            SpireMapNode current = map.get(i);
            SpireMapNode above = map.get(i + LANES);

            current.addNextFloorNode(above);
        }
        BossNode boss = new BossNode(FLOORS, 0);
        map.add(boss);

        int lastFloorStart = (FLOORS - 1) * LANES;

        for (int lane = 0; lane < LANES; lane++) {
            SpireMapNode finalNode =
                    map.get(lastFloorStart + lane);

            finalNode.addNextFloorNode(boss);
        }
    }
   
    private SpireMapNode createNode(
            NodeType type,
            int floor,
            int lane
    ) {
        return switch (type) {
            case MONSTER -> new MonsterNode(floor, lane);
            case ELITE -> new EliteNode(floor, lane);
            case SHOP -> new ShopNode(floor, lane);
            case CAMPFIRE -> new CampfireNode(floor, lane);
            case BOSS -> throw new IllegalArgumentException(
                    "The boss is created separately."
            );
        };
    }
    public List<SpireMapNode> getMap(){
        return this.map;
    }
}