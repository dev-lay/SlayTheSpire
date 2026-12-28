package map;
import java.util.ArrayList;
import java.util.List;

public class SpireMapNode {
    private int floor;
    private int position;
    private boolean visited;
    private List<SpireMapNode> nextFloorNodes;
    private NodeType nodeType;

    public SpireMapNode(int floor, int position, NodeType nodeType) {
        this.floor = floor;
        this.position = position;
        this.nodeType = nodeType;
        this.visited = false;
        this.nextFloorNodes = new ArrayList<>();
    }

    public boolean isVisited() {
        return visited;
    }

    public void addNextFloorNode(SpireMapNode node) {
        nextFloorNodes.add(node);
    }

    public int getFloor() {
        return floor;
    }

    public int getPosition() {
        return position;
    }

    public NodeType getNodeType() {
        return nodeType;
    }

    public List<SpireMapNode> getNextFloorNodes() {
        return nextFloorNodes;
    }

    public void markVisited() {
        visited = true;
    }
}
