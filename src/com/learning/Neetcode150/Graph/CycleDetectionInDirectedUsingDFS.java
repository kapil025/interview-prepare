package com.learning.Neetcode150.Graph;

import java.util.List;

public class CycleDetectionInDirectedUsingDFS {

    private Graph graph;

    public CycleDetectionInDirectedUsingDFS(Graph graph){
        this.graph = graph;
    }

    public boolean isCycleDetected(){
        boolean[] visited = new boolean[graph.getV()];
        boolean[] recPath = new boolean[graph.getV()];
        for (int i=0;i< graph.getV();i++){
            if (!visited[i]){
                if(cycleHelper(i, visited, recPath)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean cycleHelper(int current, boolean[] visited, boolean[] recPath){
        visited[current] = true;
        recPath[current] = true;
        List<Integer> neighbours = graph.getAdjList().get(current);
        for (Integer neighbour : neighbours){
            if (!visited[neighbour]){
                if(cycleHelper(neighbour, visited, recPath)){
                    return true;
                }
            }else if (recPath[neighbour]){
                return true;
            }
        }

        recPath[current] = false;
        return false;
    }

    public static void main(String[] args) {
        Graph graph = new Graph(4);
        graph.addEdgeInDirectional(1,0);
        graph.addEdgeInDirectional(0,2);
        graph.addEdgeInDirectional(2,3);
        graph.addEdgeInDirectional(3,0);

        CycleDetectionInDirectedUsingDFS cycleDetectionInDirectedUsingDFS = new CycleDetectionInDirectedUsingDFS(graph);
        System.out.print(cycleDetectionInDirectedUsingDFS.isCycleDetected());
    }
}
