package com.learning.Neetcode150.Graph;

import java.util.List;

public class CycleDetectionInUnDirectedUsingDFS {

    Graph graph;

    public CycleDetectionInUnDirectedUsingDFS(Graph graph){
        this.graph = graph;
    }

    public boolean isCycleDeted(int start){
        boolean[] visited = new boolean[graph.getV()];
        return cycleHelper(start, visited, -1);
    }

    public Boolean cycleHelper(int start, boolean[] visited, int parent){
        visited[start] = true;

        List<Integer> nbaiours = graph.getAdjList().get(start);
        for (int nabour : nbaiours){
            if (!visited[nabour]){
                if(cycleHelper(nabour,visited,start)){
                    return true;
                }
            }else{
                if(parent != nabour){
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Graph graph = new Graph(5);
        graph.addEdge(0,1);
      //  graph.addEdge(0,2);
        graph.addEdge(0,3);
       // graph.addEdge(0,2);
        graph.addEdge(1,2);
        graph.addEdge(3,4);
        CycleDetectionInUnDirectedUsingDFS cycleDetectionUsingDFS = new CycleDetectionInUnDirectedUsingDFS(graph);
       Boolean isCycle =  cycleDetectionUsingDFS.isCycleDeted(0);
       System.out.print(isCycle);
    }
}
