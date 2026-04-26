import java.util.*;

public class AStar {

    private Graph graph;
    private Map<String, Integer> heuristic;

    public AStar(Graph graph, Map<String, Integer> heuristic) {
        this.graph = graph;
        this.heuristic = heuristic;
    }

    public List<String> search(String startName, String goalName) {

        for (Node n : graph.getAllNodes()) {
            n.setG(Integer.MAX_VALUE);
            n.setH(heuristic.getOrDefault(n.name, 0));
            n.parent = null;
        }

        Node startNode = graph.getNode(startName);
        if (startNode == null) {
            throw new IllegalArgumentException("Noeud de depart introuvable");
        }

        startNode.setG(0);

        PriorityQueue<Node> openList = new PriorityQueue<>();
        Set<String> openSet = new LinkedHashSet<>();
        Set<String> closedSet = new LinkedHashSet<>();

        openList.add(startNode);
        openSet.add(startName);

        while (!openList.isEmpty()) {

            Node current = openList.poll();
            openSet.remove(current.name);

            if (current.name.equals(goalName)) {
                return buildPath(current);
            }

            closedSet.add(current.name);

            for (Edge edge : graph.getNeighbors(current.name)) {

                Node neighbor = edge.destination;

                if (closedSet.contains(neighbor.name)) continue;

                int gNew = current.g + edge.weight;

                if (gNew < neighbor.g) {
                    neighbor.parent = current;
                    neighbor.setG(gNew);
                    neighbor.setH(heuristic.getOrDefault(neighbor.name, 0));

                    if (!openSet.contains(neighbor.name)) {
                        openList.add(neighbor);
                        openSet.add(neighbor.name);
                    } else {
                        openList.remove(neighbor);
                        openList.add(neighbor);
                    }
                }
            }
        }

        return null;
    }

    private List<String> buildPath(Node node) {
        List<String> path = new ArrayList<>();
        while (node != null) {
            path.add(0, node.name);
            node = node.parent;
        }
        return path;
    }
}