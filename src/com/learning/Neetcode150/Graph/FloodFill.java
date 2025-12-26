package com.learning.Neetcode150.Graph;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FloodFill {

    private Graph graph;

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int intialColor = image[sr][sc];
        int n = image.length;
        int m = image[0].length;

        dfs(image,intialColor, color,sr,sc,n,m);
        return image;
    }

    public void dfs(int[][] image, int initialColor, int newColor, int i, int j, int n , int m){
        if (i < 0 || j <0 || i >= n || j >= m || image[i][j] != initialColor || image[i][j] == newColor){
            return;
        }

        image[i][j] = newColor;
        dfs(image,initialColor,newColor,i-1,j, n, m);
        dfs(image,initialColor,newColor,i,j+1, n,m);
        dfs(image,initialColor,newColor,i+1, j,n,m);
        dfs(image, initialColor, newColor, i, j-1,n,m);
    }

}
