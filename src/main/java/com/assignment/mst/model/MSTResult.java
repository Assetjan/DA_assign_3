package com.assignment.mst.model;

import java.util.ArrayList;
import java.util.List;

public class MSTResult {
    public final List<MSTEdge> edges = new ArrayList<>();
    public double totalCost = 0.0;
    public long operations = 0;
    public double execMs = 0.0;

    public void add(String from, String to, double w) {
        edges.add(new MSTEdge(from, to, w));
        totalCost += w;
    }

    public void incOps(long n) { operations += n; }
    public void setExecutionTimeMs(double ms) { this.execMs = ms; }

    public AlgoResult toAlgoResult() {
        AlgoResult ar = new AlgoResult();
        ar.setMstEdges(edges);
        ar.setTotalCost(totalCost);
        ar.setOperationsCount(operations);
        ar.setExecutionTimeMs(execMs);
        return ar;
    }
}
