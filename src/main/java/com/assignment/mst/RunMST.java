package com.assignment.mst;

import com.assignment.mst.model.*;
import com.assignment.mst.algo.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class RunMST {
    public static void main(String[] args) throws IOException {
        String in = args.length > 0 ? args[0] : "input_example.json";
        String out = args.length > 1 ? args[1] : "output.json";

        ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

        GraphInput graphInput = mapper.readValue(new File(in), GraphInput.class);

        List<GraphResult> results = new ArrayList<>();

        for (GraphDef g : graphInput.getGraphs()) {
            Graph graph = Graph.fromDef(g);

            PrimMST prim = new PrimMST(graph);
            long t0 = System.nanoTime();
            MSTResult primRes = prim.compute();
            long t1 = System.nanoTime();
            primRes.setExecutionTimeMs((t1 - t0) / 1_000_000.0);

            KruskalMST kr = new KruskalMST(graph);
            long t2 = System.nanoTime();
            MSTResult krRes = kr.compute();
            long t3 = System.nanoTime();
            krRes.setExecutionTimeMs((t3 - t2) / 1_000_000.0);

            GraphResult gr = new GraphResult();
            gr.setGraphId(g.getId());
            gr.setInputStats(new InputStats(graph.getVertices().size(), graph.getEdges().size()));
            gr.setPrim(primRes.toAlgoResult());
            gr.setKruskal(krRes.toAlgoResult());

            results.add(gr);
        }

        Output outObj = new Output();
        outObj.setResults(results);

        mapper.writeValue(new File(out), outObj);
        System.out.println("Wrote " + out);
    }
}
