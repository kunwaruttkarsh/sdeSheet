package sdeSheet.graph;

import java.util.ArrayList;
import java.util.HashSet;

public class numDistinctIslands {
    
}
// User function Template for Java

class Solution {

    int countDistinctIslands(int[][] grid) {
       int n = grid.length;
       int m = grid[0].length;
       boolean vis[][] = new boolean[n][m];
       HashSet<ArrayList<String>> set = new HashSet<>();
       
       for(int i = 0; i < n; i++){
           for(int j = 0; j < m; j++){
               if(grid[i][j] == 1 && vis[i][j] == false){
                   ArrayList<String> s = new ArrayList<>();
                   dfs(i,j,vis,grid,s,i,j);
                   set.add(s);
               } 
           }
       }
       
       return set.size();
       
       
    }
    
    void dfs(int row, int col, boolean[][] vis, int[][] grid, ArrayList<String> s, int row0, int col0){
        vis[row][col] = true;
        s.add(toString((row-row0),(col-col0)));
        
        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};
        
        for(int i = 0; i < 4; i++){
            int nrow = row + drow[i]; 
            int ncol = col + dcol[i];
            
            if(nrow >= 0 && nrow < grid.length && ncol >= 0 && ncol < grid[0].length && vis[nrow][ncol] == false && grid[nrow][ncol] == 1){
                dfs(nrow,ncol,vis,grid,s,row0,col0);
            }
        }
    }
    
    String toString(int i, int j){
        return Integer.toString(i)+ " " + Integer.toString(j);
    }
    
}
