package sdeSheet.graph;

import java.util.LinkedList;
import java.util.Queue;

public class rottenOranges {
    
}
class Pair{
    int first;
    int second;
    int count;
    public Pair(int first,int second, int count){
        this.first = first;
        this.second = second;
        this.count = count;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean [][] vis = new boolean[n][m];
        int max = 0;
        Queue<Pair> q = new LinkedList<Pair>();
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2){
                    q.add(new Pair(i,j,0));
                    vis[i][j] = true;
                }
            }
        }

        while(!q.isEmpty()){
            Pair p = q.poll();
            int row = p.first;
            int col = p.second;
            int count = p.count;
            if(count > max){
                max = count;
            }

            int drow[] = {-1,0,1,0};
            int dcol[] = {0,1,0,-1};

            for(int i = 0; i < 4; i++){
                int nrow = row + drow[i];
                int ncol = col + dcol[i];

                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && vis[nrow][ncol]==false && grid[nrow][ncol]==1){
                     grid[nrow][ncol] = 2;
                     vis[nrow][ncol] = true;
                     int ncount = count + 1;
                     q.add(new Pair(nrow,ncol,ncount));
                }
            }
        }

       
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 1){
                    return -1;
                }
            }
        }

        return max;
        
    }
}