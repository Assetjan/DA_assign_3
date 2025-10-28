package com.assignment.mst.model;

import java.util.List;

public class AlgoResult {
    private List<MSTEdge> mst_edges;
    private double total_cost;
    private long operations_count;
    private double execution_time_ms;

    public AlgoResult() {}

    public List<MSTEdge> getMstEdges() { return mst_edges; }
    public void setMstEdges(List<MSTEdge> mst_edges) { this.mst_edges = mst_edges; }
    public double getTotalCost() { return total_cost; }
    public void setTotalCost(double total_cost) { this.total_cost = total_cost; }
    public long getOperationsCount() { return operations_count; }
    public void setOperationsCount(long operations_count) { this.operations_count = operations_count; }
    public double getExecutionTimeMs() { return execution_time_ms; }
    public void setExecutionTimeMs(double execution_time_ms) { this.execution_time_ms = execution_time_ms; }
}
