package com.assignment.mst.algo;

import com.assignment.mst.model.*;
import java.util.*;

public class PrimMST {
    private final Graph g;
    public PrimMST(Graph g) { this.g = g; }

    private static class PQNode {
        int to, parent;
        double w;
        PQNode(int to, int parent, double w) { this.to=to; this.parent=parent; this.w=w; }
    }

    public MSTResult compute() {
        MSTResult res = new MSTResult();
        int n = g.getVertices().size();
        if (n==0) return res;

        boolean[] used = new boolean[n];
        PriorityQueue<PQNode> pq = new PriorityQueue<>(Comparator.comparingDouble(a->a.w));
        long ops = 0;

        used[0] = true;
        for (Edge e : g.getAdj().get(0)) {
            int v = (e.u==0? e.v : e.u);
            pq.add(new PQNode(v, 0, e.w));
            ops++;
        }

        int taken = 0;
        while (!pq.isEmpty() && taken < n-1) {
            PQNode cur = pq.poll(); ops++;
            if (used[cur.to]) continue;
            used[cur.to] = true;
            taken++;

            String from = g.getVertices().get(cur.parent);
            String to = g.getVertices().get(cur.to);
            res.add(from, to, cur.w);

            for (Edge e : g.getAdj().get(cur.to)) {
                int v = (e.u==cur.to? e.v : e.u);
                if (!used[v]) {
                    pq.add(new PQNode(v, cur.to, e.w));
                    ops++;
                }
            }
        }

        res.incOps(ops);
        return res;
    }
}
