package com.learning.Neetcode150.Graph;

import java.util.List;
import java.util.Stack;

public class TopologicalSorting {

    // only perform directional & non cycliclic graph

    private Graph graph;

    public TopologicalSorting(Graph graph){
        this.graph = graph;
    }

    void dfs(){
        boolean[] visited = new boolean[graph.getV()];
        Stack<Integer> stack = new Stack<>();
        for (int i=0;i< graph.getV();i++){
            if (!visited[i]){
                dfsHelper(i,visited,stack);
            }
        }

        while (!stack.empty()){
            System.out.println(stack.pop());
        }
    }

    void dfsHelper(int current, boolean[] visited, Stack<Integer> stack){
        visited[current] = true;

        List<Integer> neighbours = graph.getAdjList().get(current);
        for (Integer neighbour : neighbours){
            if(!visited[neighbour]){
                dfsHelper(neighbour, visited, stack);
            }
        }
        stack.push(current);
    }

    public static void main(String[] args) {
        Graph graph = new Graph(6);
        graph.addEdgeInDirectional(5,0);
        graph.addEdgeInDirectional(5,2);
        graph.addEdgeInDirectional(4,0);
        graph.addEdgeInDirectional(4,1);
        graph.addEdgeInDirectional(2,3);
        graph.addEdgeInDirectional(3,1);

        TopologicalSorting topologicalSorting = new TopologicalSorting(graph);
        topologicalSorting.dfs();

    }

}
