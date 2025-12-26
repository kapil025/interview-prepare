package com.learning.Neetcode150.Graph;

import java.util.*;

public class CycleDetectionInUnDirectedUsingBFS {

    Graph graph;

    public CycleDetectionInUnDirectedUsingBFS(Graph graph){
        this.graph = graph;
    }

    public Boolean isCycleDetected(int start){
        // node -> parent
        Map<Integer, Integer> map = new HashMap<>();
        map.put(start,-1);

        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);

        boolean[] visited = new boolean[graph.getV()];
        visited[start] = true;

        while (queue.size() > 0){
            int node = queue.poll();

            List<Integer> neighbours = graph.getAdjList().get(node);
            for (int neighbour : neighbours){
                if(!visited[neighbour]){
                    queue.add(neighbour);
                    map.put(neighbour, node);
                    visited[neighbour] = true;
                }else{
                    if(neighbour != map.get(node)){
                        return true;
                    }
                }
            }
        }
        return false;
    }


    public static void main(String[] args) {
        Graph graph = new Graph(5);
        graph.addEdge(0,1);
         graph.addEdge(0,2);
        graph.addEdge(0,3);
        graph.addEdge(1,2);
        graph.addEdge(3,4);
        CycleDetectionInUnDirectedUsingBFS cycleDetectionUsingBFS = new CycleDetectionInUnDirectedUsingBFS(graph);
        Boolean isCycle =  cycleDetectionUsingBFS.isCycleDetected(0);
        System.out.print(isCycle);
    }
}
