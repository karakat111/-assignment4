package graph;

import java.util.HashMap;
import java.util.Map;

public class WeightedGraph<V> {
    private Map<Vertex<V>, Integer> map = new HashMap<>();
    private boolean undirected;

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(Vertex<V> v) {
        map.put(v, map.size());
    }

    public void addEdge(Vertex<V> source, Vertex<V> dest, double weight) {
        if (!map.containsKey(source)) addVertex(source);
        if (!map.containsKey(dest)) addVertex(dest);

        source.addAdjacentVertex(dest, weight);
        if (undirected) {
            dest.addAdjacentVertex(source, weight);
        }
    }

    public boolean hasVertex(Vertex<V> v) {
        return map.containsKey(v);
    }

    public boolean hasEdge(Vertex<V> source, Vertex<V> dest) {
        return source.getAdjacentVertices().containsKey(dest);
    }

    public Map<Vertex<V>, Integer> getMap() {
        return map;
    }
}