package com.learning.Neetcode150.Graph;

import java.util.ArrayList;
import java.util.List;

public class PecificAtlant {

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        List<List<Integer>> list = new ArrayList<>();

        int n = heights.length;
        int m = heights[0].length;

        boolean[][] visited = new boolean[n][m];
        for (int i=0;i<n;i++){
            for (int j=0;j<m;j++){

                reachPecific(heights[i][j], heights,visited,i,j,n,m );
                List<Integer> subList = new ArrayList<>();
                subList.add(i);
                subList.add(j);
            }
        }

        return list;
    }

    public boolean reachPecific(int start, int[][] heights, boolean[][] visited, int i, int j, int n, int m){

        if (i < 0 || j < 0 || heights[i][j] < start){
            return true;
        }
        visited[i][j] = true;
        boolean top = reachPecific(heights[i][j],heights,visited,i-1,j,n,m);
        boolean left = reachPecific(heights[i][j],heights,visited,i,j-1,n,m);

        return top || left;
    }

    public static void main(String[] args) {
        int[][] heaight =   {
                {4,2,7,3,4},
                {7,4,6,4,7},
                {6,3,5,3,6}
        };
        PecificAtlant pecificAtlant = new PecificAtlant();
        pecificAtlant.pacificAtlantic(heaight);
    }
}
