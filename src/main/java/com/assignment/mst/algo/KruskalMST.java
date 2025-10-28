package com.assignment.mst.algo;

import com.assignment.mst.model.*;
import java.util.*;

public class KruskalMST {
    private final Graph g;

    public KruskalMST(Graph g) { this.g = g; }

    private static class DSU {
        int[] p, r;
        long ops = 0;
        DSU(int n) { p = new int[n]; r = new int[n]; for (int i=0;i<n;i++) p[i]=i; }
        int find(int x) {
            ops++;
            if (p[x]==x) return x;
            p[x] = find(p[x]);
            return p[x];
        }
        boolean union(int a, int b) {
            ops++;
            a = find(a); b = find(b);
            if (a==b) return false;
            if (r[a]<r[b]) { int t=a;a=b;b=t; }
            p[b]=a;
            if (r[a]==r[b]) r[a]++;
            return true;
        }
    }

    public MSTResult compute() {
        MSTResult res = new MSTResult();
        int n = g.getVertices().size();

        List<Edge> all = new ArrayList<>(g.getEdges());
        final long[] cmp = {0};
        all.sort((e1,e2)->{
            cmp[0]++;
            return Double.compare(e1.w, e2.w);
        });
        res.incOps(cmp[0]);

        DSU dsu = new DSU(n);
        for (Edge e : all) {
            if (dsu.union(e.u, e.v)) {
                String from = g.getVertices().get(e.u);
                String to = g.getVertices().get(e.v);
                res.add(from, to, e.w);
                if (res.edges.size()==n-1) break;
            }
        }
        res.incOps(dsu.ops);
        return res;
    }
}
