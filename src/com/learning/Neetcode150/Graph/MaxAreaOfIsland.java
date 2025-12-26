package com.learning.Neetcode150.Graph;

public class MaxAreaOfIsland {

    int area = 0;
    public int maxAreaOfIsland(int[][] grid) {

        int maxArea = 0;
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n][m];

        for (int i = 0;i<n;i++){
            for (int j=0;j<m;j++){
                if (grid[i][j] == 1 && !visited[i][j]){
                    area = 0;
                    dfs(grid,visited,n,m,i,j);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }


    public void dfs(int[][] grid, boolean[][] visited, int n, int m ,int i, int j){

        if (i < 0 || j < 0 || i >= n || j >= m || visited[i][j] || grid[i][j] != 1){
            return;
        }

        visited[i][j] = true;
        area++;
        dfs(grid, visited,n,m,i-1,j); // top
        dfs(grid, visited,n,m, i,j+1); // right
        dfs(grid,visited,n,m,i+1,j); // bottom


        dfs(grid, visited,n,m,i,j-1); // left
    }

    public static void main(String[] args) {
        MaxAreaOfIsland maxAreaOfIsland = new MaxAreaOfIsland();
        int[][] grid= {{0,1,1,0,1},{1,0,1,0,1},{0,1,1,0,1},{0,1,0,0,1}};
        int count = maxAreaOfIsland.maxAreaOfIsland(grid);
        System.out.print(count);
    }
}
