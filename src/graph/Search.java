package graph;

import java.util.*;

public abstract class Search<V> {
    protected Vertex<V> source;
    protected Set<Vertex<V>> visited = new HashSet<>();
    protected Map<Vertex<V>, Vertex<V>> edgeTo = new HashMap<>();

    public Search(Vertex<V> source) {
        this.source = source;
    }

    public boolean hasPathTo(Vertex<V> v) {
        return visited.contains(v);
    }

    public Iterable<Vertex<V>> pathTo(Vertex<V> v) {
        if (!hasPathTo(v)) return null;

        LinkedList<Vertex<V>> path = new LinkedList<>();
        for (Vertex<V> x = v; !x.equals(source); x = edgeTo.get(x)) {
            path.addFirst(x);
        }
        path.addFirst(source);
        return path;
    }
}