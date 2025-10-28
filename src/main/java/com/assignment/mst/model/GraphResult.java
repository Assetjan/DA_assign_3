package com.assignment.mst.model;

public class GraphResult {
    private int graph_id;
    private InputStats input_stats;
    private AlgoResult prim;
    private AlgoResult kruskal;

    public GraphResult() {}

    public int getGraphId() { return graph_id; }
    public void setGraphId(int id) { this.graph_id = id; }

    public InputStats getInputStats() { return input_stats; }
    public void setInputStats(InputStats s) { this.input_stats = s; }

    public AlgoResult getPrim() { return prim; }
    public void setPrim(AlgoResult prim) { this.prim = prim; }

    public AlgoResult getKruskal() { return kruskal; }
    public void setKruskal(AlgoResult kruskal) { this.kruskal = kruskal; }
}
