package sdeSheet.graph;

import java.util.PriorityQueue;

public class pathWIthMInEffort {
    
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;

        int[] drow = {-1,0,1,0};
        int[] dcol = {0,1,0,-1};

        int[][] dist = new int[n][m];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                dist[i][j] = (int)1e9;
            }
        }

        dist[0][0] = 0;

        PriorityQueue<Tuple> pq = new PriorityQueue<>((x,y) -> x.effort - y.effort);
        pq.add(new Tuple(0,0,0));

        while(!pq.isEmpty()){
            Tuple t = pq.poll();
            int effort = t.effort;
            int row = t.row;
            int col = t.col;

            if(row == n-1 && col == m-1) return dist[n-1][m-1];
            
            for(int i = 0; i < 4; i++){
                int nrow = row + drow[i];
                int ncol = col + dcol[i];

                if(nrow >= 0 && nrow < n &&
                   ncol >= 0 && ncol < m ){
                    int nEffort = Math.max(Math.abs(heights[nrow][ncol] - heights[row][col]), effort);

                    if(nEffort <  dist[nrow][ncol]){
                        dist[nrow][ncol] = nEffort;
                        pq.add(new Tuple(nEffort, nrow, ncol));
                    }
                   }
            }
        }
       
         return 0;

         

    }
}
class Tuple{
    int effort;
    int row;
    int col;
    Tuple(int effort, int row, int col){
        this.effort = effort;
        this.row = row;
        this.col = col;
    }
}