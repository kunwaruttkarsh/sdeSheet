package sdeSheet.graph;

import java.util.LinkedList;
import java.util.Queue;

public class shortestPathinBinaryMatrix {

    public int shortestPathBinaryMatrix(int[][] grid) {

        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;

        int[] drow = {-1,-1,-1,0,0,1,1,1};
        int[] dcol = {-1,0,1,-1,1,-1,0,1};

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0,0,1});

        grid[0][0] = 1;

        while(!q.isEmpty()){

            int[] curr = q.poll();
            int row = curr[0];
            int col = curr[1];
            int dist = curr[2];

            if(row == n-1 && col == n-1)
                return dist;

            for(int i = 0; i < 8; i++){

                int nrow = row + drow[i];
                int ncol = col + dcol[i];

                if(nrow>=0 && ncol>=0 &&
                   nrow<n && ncol<n &&
                   grid[nrow][ncol] == 0){

                    grid[nrow][ncol] = 1;
                    q.add(new int[]{nrow,ncol,dist+1});
                }
            }
        }
        return -1;

     }
}
