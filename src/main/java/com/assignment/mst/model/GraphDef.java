package com.assignment.mst.model;

import java.util.List;

public class GraphDef {
    private int id;
    private List<String> nodes;
    private List<EdgeDef> edges;

    public GraphDef() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public List<String> getNodes() { return nodes; }
    public void setNodes(List<String> nodes) { this.nodes = nodes; }

    public List<EdgeDef> getEdges() { return edges; }
    public void setEdges(List<EdgeDef> edges) { this.edges = edges; }
}
