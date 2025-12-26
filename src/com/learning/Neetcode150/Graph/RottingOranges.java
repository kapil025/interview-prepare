package com.learning.Neetcode150.Graph;

public class RottingOranges {

    /*public int orangesRotting(int[][] grid) {
        int count = 0;

        Queue<Pair<Pair<Integer, Integer>, Integer>> queue = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];

        for (int i = 0; i<n;i++){
            for (int j=0; j < m;j++){
                if (grid[i][j] == 2){
                    Pair<Integer, Integer> node = new Pair<>(i,j);
                    Pair<Pair<Integer, Integer>, Integer> time = new Pair<>(node, 0);
                    queue.add(time);
                    visited[i][j] = true;
                }
            }
        }


        while (queue.size() > 0){
            // first need to pop i , j , time from front
            Pair<Pair<Integer, Integer>, Integer> node = queue.poll();
            Pair<Integer, Integer> pair1 = node.getKey();
            int i = pair1.getKey();
            int j = pair1.getValue();
            int time = node.getValue();

            count = Math.max(count,time);
            // now we need to call for neighbour

            if(i-1 >= 0  && !visited[i-1][j] && grid[i-1][j] == 1){
                Pair<Integer, Integer> newNode = new Pair<>(i-1,j);
                Pair<Pair<Integer, Integer>, Integer> newTime = new Pair<>(newNode, time+1);
                queue.add(newTime);
                visited[i-1][j] = true;
            }

            if(j+1 < m  && !visited[i][j+1] && grid[i][j+1] == 1){
                Pair<Integer, Integer> newNode = new Pair<>(i,j+1);
                Pair<Pair<Integer, Integer>, Integer> newTime = new Pair<>(newNode, time+1);
                queue.add(newTime);
                visited[i][j+1] = true;
            }

            if(i+1 < n  && !visited[i+1][j] && grid[i+1][j] == 1){
                Pair<Integer, Integer> newNode = new Pair<>(i+1,j);
                Pair<Pair<Integer, Integer>, Integer> newTime = new Pair<>(newNode, time+1);
                queue.add(newTime);
                visited[i+1][j] = true;
            }

            if(j-1 >= 0  && !visited[i][j-1] && grid[i][j-1] == 1){
                Pair<Integer, Integer> newNode = new Pair<>(i,j-1);
                Pair<Pair<Integer, Integer>, Integer> newTime = new Pair<>(newNode, time+1);
                queue.add(newTime);
                visited[i][j-1] = true;
            }
        }

        for (int i = 0;i<n;i++){
            for (int j=0;j<m;j++){
                if (grid[i][j] == 1 && !visited[i][j]){
                    return -1;
                }
            }
        }
        return count;
    }
*/

}
