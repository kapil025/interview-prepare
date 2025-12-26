package com.learning.Neetcode150.Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


public class Graph {
    int V;
    List<List<Integer>> adjList;
    List<List<Edge>> adjEdgeList;

    public Graph(int v){
        this.V = v;
        adjList = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adjList.add(new ArrayList<>());
        }

        adjEdgeList = new ArrayList<>();
        for (int i=0;i<V;i++){
            adjEdgeList.add(new ArrayList<>());
        }
    }

    public int getV(){
        return V;
    }

    public List<List<Integer>> getAdjList(){
        return adjList;
    }

    public List<List<Edge>> getAdjEdgeList(){
        return adjEdgeList;
    }

    void addWeightedEdge(int src, int dest, int weight){
        Edge edge = new Edge(dest, weight);
        adjEdgeList.get(src).add(edge);
    }
    /*
    *u = src and v destination
     */
    void addEdge(int u, int v){
        adjList.get(u).add(v);
        adjList.get(v).add(u);
    }

    void addEdgeInDirectional(int u, int v){
        adjList.get(u).add(v);
       // adjList.get(v).add(u);
    }

    void bfs(int start){
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);

        boolean[] visited = new boolean[V];
        visited[start] = true;
        while (queue.size() > 0){
            int node = queue.poll();
            System.out.print(node);

            for (int u : adjList.get(node)){
                if(!visited[u]){
                    visited[u] = true;
                    queue.add(u);
                }
            }
        }
    }

    public void dfs(int start){
        boolean[] visited = new boolean[V];
        dfsHelper(start, visited);
    }

    void dfsHelper(int start, boolean[] visited){
        visited[start] = true;
        System.out.print(start);

        List<Integer> list = adjList.get(start);

        for (Integer V : list){
            if (!visited[V]){
                dfsHelper(V, visited);
            }
        }
    }

    public void printGraph() {
        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int node : adjList.get(i)) {
                System.out.print(node + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Graph graph = new Graph(5);
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);

        graph.bfs(0);
        System.out.println("-------------");
        graph.dfs(0);
    }


    class Edge{
        public int dest;
        public int weight;

        public Edge(){}

        public Edge(int dest, int weight){
            this.dest = dest;
            this.weight = weight;
        }
    }
}
