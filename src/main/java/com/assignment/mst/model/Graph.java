package com.assignment.mst.model;

import java.util.*;

public class Graph {
    private final Map<String, Integer> indexOf = new HashMap<>();
    private final List<String> vertices = new ArrayList<>();
    private final List<Edge> edges = new ArrayList<>();
    private final List<List<Edge>> adj = new ArrayList<>();

    public static Graph fromDef(GraphDef def) {
        Graph g = new Graph();
        for (String v : def.getNodes()) {
            g.addVertex(v);
        }
        for (EdgeDef e : def.getEdges()) {
            g.addUndirectedEdge(e.getFrom(), e.getTo(), e.getWeight());
        }
        return g;
    }

    public void addVertex(String name) {
        if (indexOf.containsKey(name)) return;
        indexOf.put(name, vertices.size());
        vertices.add(name);
        adj.add(new ArrayList<>());
    }

    public void addUndirectedEdge(String from, String to, double w) {
        int u = indexOf.get(from);
        int v = indexOf.get(to);
        Edge e = new Edge(u, v, w);
        edges.add(e);
        adj.get(u).add(e);
        adj.get(v).add(e);
    }

    public List<String> getVertices() { return vertices; }
    public List<Edge> getEdges() { return edges; }
    public List<List<Edge>> getAdj() { return adj; }
    public int idx(String name) { return indexOf.get(name); }
    public String name(int idx) { return vertices.get(idx); }
}
