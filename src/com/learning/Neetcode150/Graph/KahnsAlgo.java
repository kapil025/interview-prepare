package com.learning.Neetcode150.Graph;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class KahnsAlgo {

    //calculate in dgree for each node
    // create a queue and push 0 indgree element in queue
    //BFS loop
    //neighbour indgree value -- and if that indgree value is 0 then push that element to queue
    private Graph graph;

    public KahnsAlgo(Graph graph){
        this.graph = graph;
    }

    public void kahnsAlgo(){
        int[] indegree = new int[graph.getV()];
        for (int u = 0; u < graph.getV(); u++) {
            for (int v : graph.getAdjList().get(u)) {
                indegree[v]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();

        for (int i=0; i< graph.getV();i++){
            if (indegree[i] == 0){
                queue.add(i);
            }
        }

        while(queue.size() >0){
            int current = queue.poll();
            System.out.println(current);

            List<Integer> neighbours = graph.getAdjList().get(current);

            for (int i=0;i<neighbours.size();i++){
                indegree[neighbours.get(i)]--;
                if (indegree[neighbours.get(i)] == 0){
                    queue.add(neighbours.get(i));
                }
            }
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph(6);
        graph.addEdgeInDirectional(5,0);
        graph.addEdgeInDirectional(5,2);
        graph.addEdgeInDirectional(4,0);
        graph.addEdgeInDirectional(4,1);
        graph.addEdgeInDirectional(2,3);
        graph.addEdgeInDirectional(3,1);

        KahnsAlgo kahnsAlgo = new KahnsAlgo(graph);
        kahnsAlgo.kahnsAlgo();
    }


}
