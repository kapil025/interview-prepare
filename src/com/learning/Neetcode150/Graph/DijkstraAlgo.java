package com.learning.Neetcode150.Graph;

public class DijkstraAlgo {
    // this algo aminly use to find sortest path from u to v in weighted graph
    // this will apply only for positive weighted graphs


    private Graph graph;

    public DijkstraAlgo(Graph graph){
        this.graph = graph;
    }


    public static void main(String[] args) {
        Graph graph = new Graph(6);
        graph.addWeightedEdge(0,1,2);
        graph.addWeightedEdge(0,2,4);

        graph.addWeightedEdge(1,2,1);
        graph.addWeightedEdge(1,3,7);

        graph.addWeightedEdge(2,4,3);

        graph.addWeightedEdge(3,5,1);

        graph.addWeightedEdge(4,3,2);
        graph.addWeightedEdge(4,5,5);
    }
}
