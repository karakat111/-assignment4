package graph;

import java.util.*;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo = new HashMap<>();

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> source) {
        super(source);
        dijkstra(graph, source);
    }

    private void dijkstra(WeightedGraph<V> graph, Vertex<V> start) {
        // Initialize distances to infinity
        for (Vertex<V> v : graph.getMap().keySet()) {
            distTo.put(v, Double.MAX_VALUE);
        }
        distTo.put(start, 0.0);

        PriorityQueue<Vertex<V>> pq = new PriorityQueue<>(
                Comparator.comparingDouble(v -> distTo.getOrDefault(v, Double.MAX_VALUE))
        );
        pq.add(start);
        visited.add(start);

        while (!pq.isEmpty()) {
            Vertex<V> current = pq.poll();

            for (Map.Entry<Vertex<V>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<V> neighbor = entry.getKey();
                double weight = entry.getValue();

                double newDist = distTo.get(current) + weight;
                if (newDist < distTo.getOrDefault(neighbor, Double.MAX_VALUE)) {
                    distTo.put(neighbor, newDist);
                    edgeTo.put(neighbor, current);
                    visited.add(neighbor);
                    pq.add(neighbor);
                }
            }
        }
    }

    public double distanceTo(Vertex<V> v) {
        return distTo.getOrDefault(v, Double.MAX_VALUE);
    }
}