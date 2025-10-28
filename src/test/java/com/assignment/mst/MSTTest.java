package com.assignment.mst;

import com.assignment.mst.model.*;
import com.assignment.mst.algo.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import java.io.File;
import static org.junit.jupiter.api.Assertions.*;

public class MSTTest {
    @Test
    public void totalsMatchOnExample() throws Exception {
        ObjectMapper om = new ObjectMapper();
        GraphInput gi = om.readValue(new File("input_example.json"), GraphInput.class);
        for (GraphDef gd : gi.getGraphs()) {
            Graph g = Graph.fromDef(gd);
            double primCost = new PrimMST(g).compute().totalCost;
            double krCost = new KruskalMST(g).compute().totalCost;
            assertEquals(primCost, krCost, 1e-9, "MST total costs must match for graph id="+gd.getId());
        }
    }
}
