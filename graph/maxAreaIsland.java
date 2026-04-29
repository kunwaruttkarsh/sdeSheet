package sdeSheet.graph;

public class maxAreaIsland {
    
}
class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int max = 0;
        boolean vis[][] = new boolean[grid.length][grid[0].length];

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(!vis[i][j] && grid[i][j] == 1){
                    int count = dfs(i,j,grid,vis);
                    if(count>max) max = count;
                }
            }
        }
        return max;
        
    }

    public int dfs(int row, int col, int[][] grid, boolean[][] vis){
        vis[row][col] = true;
        int area = 1;

        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};

        for(int i = 0; i < 4; i++){
            int nrow = row + drow[i];
            int ncol = col + dcol[i];

            if(nrow >= 0 && nrow < grid.length && 
               ncol >= 0 && ncol < grid[0].length && 
               vis[nrow][ncol] == false && grid[nrow][ncol] == 1){

                area += dfs(nrow,ncol,grid,vis);
            }
        }
        return area;
    }
}