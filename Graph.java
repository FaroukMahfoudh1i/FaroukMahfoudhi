import java.util.*;

public class Graph {

    private Map<String, Node> nodes = new LinkedHashMap<>();
    private Map<String, List<Edge>> adj = new LinkedHashMap<>();

    public void addNode(String name) {
        if (!nodes.containsKey(name)) {
            nodes.put(name, new Node(name));
            adj.put(name, new ArrayList<>());
        }
    }

    public void addEdge(String srcName, String dstName, int weight) {
        addNode(srcName);
        addNode(dstName);

        Node src = nodes.get(srcName);
        Node dst = nodes.get(dstName);

        adj.get(srcName).add(new Edge(src, dst, weight));
        adj.get(dstName).add(new Edge(dst, src, weight)); // bidirectionnel
    }

    public Node getNode(String name) {
        return nodes.get(name);
    }

    public Collection<Node> getAllNodes() {
        return nodes.values();
    }

    public List<Edge> getNeighbors(String name) {
        return adj.getOrDefault(name, new ArrayList<>());
    }
}