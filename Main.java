import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("TP A* - Mini GPS Tunisie");

        Graph graph = new Graph();

        graph.addEdge("Tunis",    "Sousse",   140);
        graph.addEdge("Tunis",    "Kairouan", 160);
        graph.addEdge("Sousse",   "Kairouan",  90);
        graph.addEdge("Sousse",   "Sfax",     130);
        graph.addEdge("Kairouan", "Gafsa",    200);
        graph.addEdge("Sfax",     "Gafsa",    150);
        graph.addEdge("Gafsa",    "Tozeur",    90);

        Map<String, Integer> heuristic = new HashMap<>();
        heuristic.put("Tunis",    400);
        heuristic.put("Sousse",   300);
        heuristic.put("Kairouan", 250);
        heuristic.put("Sfax",     230);
        heuristic.put("Gafsa",    100);
        heuristic.put("Tozeur",     0);

        AStar astar = new AStar(graph, heuristic);

        List<String> path = astar.search("Tunis", "Tozeur");

        if (path != null) {
            System.out.println("Chemin : " + String.join(" -> ", path));

            int cost = 0;
            for (int i = 0; i < path.size() - 1; i++) {
                String from = path.get(i);
                String to = path.get(i + 1);

                for (Edge e : graph.getNeighbors(from)) {
                    if (e.destination.name.equals(to)) {
                        cost += e.weight;
                        break;
                    }
                }
            }

            System.out.println("Cout : " + cost + " km");

        } else {
            System.out.println("Aucun chemin trouve");
        }
    }
}