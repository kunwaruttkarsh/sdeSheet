package sdeSheet.graph;

import java.util.LinkedList;
import java.util.Queue;

public class distMatrix {
    
}
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int [][] dist = new int [m][n];
        boolean [][] vis = new boolean[m][n];
        
        Queue<Triplet> q = new LinkedList<>();

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(mat[i][j]==0){
                    vis[i][j] = true;
                    dist[i][j] = 0;
                    q.add(new Triplet(i,j,0));
                }
            }
        }

        int drow[] = {-1,0,1,0};
        int dcol[] = {0,1,0,-1};

        while(!q.isEmpty()){
            Triplet t = q.poll();
            int row = t.row;
            int col = t.col;
            int distance = t.dist;

            for(int i = 0; i < 4; i++){
                int nrow = row + drow[i];
                int ncol = col + dcol[i];

                if(nrow >= 0 && nrow < m && ncol >= 0 && ncol < n && vis[nrow][ncol]==false){
                    vis[nrow][ncol] = true;
                    dist[nrow][ncol] = distance + 1;
                    q.add(new Triplet(nrow,ncol,distance+1));
                 }
            }
        }
        return dist;
    }
}
class Triplet{
    int row;
    int col;
    int dist;

    public Triplet(int row, int col, int dist){
        this.row = row;
        this.col = col;
        this.dist = dist;
    }
}