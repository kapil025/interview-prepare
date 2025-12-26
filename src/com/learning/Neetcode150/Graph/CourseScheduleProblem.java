package com.learning.Neetcode150.Graph;

import java.util.List;
import java.util.Stack;

public class CourseScheduleProblem {

    private Graph graph;

    public CourseScheduleProblem(){

    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        graph = new Graph(numCourses);

        for (int i=0;i< prerequisites.length;i++){
            int[] courses = prerequisites[i];
            graph.addEdgeInDirectional(courses[0], courses[1]);
        }

        boolean[] visited = new boolean[numCourses];
        boolean[] recPath = new boolean[numCourses];
        for (int i=0; i<numCourses; i++){
            if (!visited[i]){
                if (cycleHelper(i,visited, recPath)){
                    return false;
                }
            }
        }
        return true;
    }

    boolean cycleHelper(int current, boolean[] visited, boolean[] recPath){
        visited[current] = true;
        recPath[current] = true;

        List<Integer> neighbours = graph.getAdjList().get(current);
        for (Integer neighbour : neighbours){
            if (!visited[neighbour]){
                if(cycleHelper(neighbour, visited, recPath)){
                    return true;
                }
            }else if(recPath[neighbour]){
                return true;
            }
        }

        recPath[current] = false;
        return false;
    }


}
