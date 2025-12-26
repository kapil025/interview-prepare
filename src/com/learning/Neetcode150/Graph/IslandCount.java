package com.learning.Neetcode150.Graph;

public class IslandCount {

    public int numIslands(char[][] grid) {
        int countOfIsland = 0;
       int n = grid.length;
       int m = grid[0].length;
       boolean[][] visited = new boolean[n][m];

       for (int i =0;i<n;i++){
           for (int j=0;j<m;j++){
               if (grid[i][j] =='1' && !visited[i][j]){
                   usingDfs(grid,visited,i,j, n ,m);
                   countOfIsland++;
               }
           }
       }
        return countOfIsland;
    }

    public void usingDfs(char[][] grid,boolean[][] visited,int i,int j , int n, int m){
        if (i < 0 || j<0 || i >= n || j >= m || visited[i][j] || grid[i][j] != '1'){
            return;
        }

        visited[i][j] = true;
        usingDfs(grid, visited, i-1, j, n,m); // top
        usingDfs(grid, visited, i, j+1, n,m);  //right
        usingDfs(grid, visited, i+1, j, n , m);  //bottom
        usingDfs(grid, visited, i, j-1,n,m);  // left
    }
}
