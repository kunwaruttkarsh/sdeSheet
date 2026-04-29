package sdeSheet.graph;

public class numEnclaves {

    
}
class Solution {
    public int numEnclaves(int[][] grid) {
       int n = grid.length;
       int m = grid[0].length;
       boolean vis [][] = new boolean[n][m];

       for(int i = 0; i < n; i++){
        if(grid[i][0] == 1){
            dfs(i,0,vis,grid);
        }

        if(grid[i][m-1] == 1){
            dfs(i,m-1,vis,grid);
        }
       }

       for(int i = 0; i < m; i++){
        if(grid[0][i] == 1){
            dfs(0,i,vis,grid);
        }

        if(grid[n-1][i] == 1){
            dfs(n-1,i,vis,grid);
        }
       }

       int enclaves = 0;

       for(int i = 0; i < n; i++){
        for(int j = 0; j < m; j++){
            if(grid[i][j] == 1 && vis[i][j] == false){
                enclaves++;
            }
        }
       }
       return enclaves;

    }

    void dfs(int row, int col, boolean[][] vis, int[][] grid){
        vis[row][col] = true;
        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};

        for(int i = 0; i < 4; i++){
            int nrow = row + drow[i];
            int ncol = col + dcol[i];

            if(nrow >= 0 && nrow < grid.length && ncol >= 0 && ncol < grid[0].length && grid[nrow][ncol] == 1 && vis[nrow][ncol] == false){
                dfs(nrow,ncol,vis,grid);
            }
        }
    }
}