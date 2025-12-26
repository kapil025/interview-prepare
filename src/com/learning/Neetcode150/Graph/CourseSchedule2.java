package com.learning.Neetcode150.Graph;

import java.util.List;
import java.util.Stack;

public class CourseSchedule2 {

    private Graph graph;

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        graph = new Graph(numCourses);

        for (int i=0;i< prerequisites.length;i++){
            int[] courses = prerequisites[i];
            graph.addEdgeInDirectional(courses[0],courses[1]);
        }

        boolean[] visited = new boolean[numCourses];
        boolean[] recPath = new boolean[numCourses];
        Stack<Integer> stack = new Stack<>();
        for (int i =0;i< numCourses;i++){
            if (!visited[i]){
                if(topologicalOrder(i, visited, stack, recPath)){
                    return new int[0];
                }
            }
        }

        int[] ans = new int[stack.size()];
        int i = stack.size()-1;
        while (!stack.empty()){
            ans[i] = stack.pop();
            i--;
        }
        return ans;

    }

    public boolean topologicalOrder(int current, boolean[] visited, Stack<Integer> stack, boolean[] recPath){
        visited[current] = true;
        recPath[current] = true;

        List<Integer> neighbours = graph.getAdjList().get(current);
        for (Integer neighbour : neighbours){
            if (!visited[neighbour]){
                if (topologicalOrder(neighbour, visited, stack, recPath)){
                    return true;
                }
            }else if(recPath[neighbour]){
                return true;
            }
        }

        stack.push(current);
        recPath[current] = false;
        return false;
    }
}
