package graph;

public class Main {
    public static void main(String[] args) {

        Vertex<String> almaty    = new Vertex<>("Almaty");
        Vertex<String> astana    = new Vertex<>("Astana");
        Vertex<String> shymkent  = new Vertex<>("Shymkent");
        Vertex<String> karaganda = new Vertex<>("Karaganda");
        Vertex<String> aktobe    = new Vertex<>("Aktobe");
        Vertex<String> taraz     = new Vertex<>("Taraz");

        WeightedGraph<String> graph = new WeightedGraph<>(true);
        graph.addEdge(almaty,    astana,    1200);
        graph.addEdge(almaty,    shymkent,  580);
        graph.addEdge(shymkent,  taraz,     130);
        graph.addEdge(shymkent,  karaganda, 900);
        graph.addEdge(astana,    karaganda, 200);
        graph.addEdge(astana,    aktobe,    700);
        graph.addEdge(aktobe,    karaganda, 500);

        System.out.println("=== BFS from Almaty ===");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, almaty);

        printPath(bfs, astana);
        printPath(bfs, taraz);
        printPath(bfs, aktobe);

        System.out.println("\n=== Dijkstra from Almaty ===");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, almaty);

        printPath(dijkstra, astana);
        printPath(dijkstra, taraz);
        printPath(dijkstra, aktobe);

        System.out.printf("%nDistance Almaty → Astana : %.0f km%n",
                dijkstra.distanceTo(astana));
        System.out.printf("Distance Almaty → Aktobe : %.0f km%n",
                dijkstra.distanceTo(aktobe));
    }

    private static <V> void printPath(Search<V> search, Vertex<V> dest) {
        System.out.print("Path to " + dest + ": ");
        Iterable<Vertex<V>> path = search.pathTo(dest);
        if (path == null) {
            System.out.println("no path");
        } else {
            path.forEach(v -> System.out.print(v + " "));
            System.out.println();
        }
    }
}