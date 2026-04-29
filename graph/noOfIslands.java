package sdeSheet.graph;

import java.util.LinkedList;
import java.util.Queue;

public class noOfIslands{
    public static void main(String[] args) {
        
    }


//four direction islands diagonal not connected 
// private void bfs(int row, int col, char[][] grid, boolean[][] vis) {
//     vis[row][col] = true;

//     int n = grid.length;
//     int m = grid[0].length;

//     Queue<Pair> q = new LinkedList<>();
//     q.add(new Pair(row, col));

//     int[] drow = {-1, 0, 1, 0};
//     int[] dcol = {0, 1, 0, -1};

//     while (!q.isEmpty()) {
//         Pair p = q.poll();
//         int ro = p.first;
//         int co = p.second;

//         for (int i = 0; i < 4; i++) {
//             int nrow = ro + drow[i];
//             int ncol = co + dcol[i];

//             if (nrow >= 0 && nrow < n &&
//                 ncol >= 0 && ncol < m &&
//                 !vis[nrow][ncol] &&
//                 grid[nrow][ncol] == '1') {

//                 vis[nrow][ncol] = true;
//                 q.add(new Pair(nrow, ncol));
//             }
//         }
//     }
// }
}


class Pair{
    int first;
    int second;

    Pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}

class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean vis[][] = new boolean[n][m];
        int islands = 0;

        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                if(grid[row][col] == 1 && !vis[row][col] ){
                    islands++;
                    bfs(row,col,grid,vis);
                }
            }
        }
        return islands;
    }


    //8 diretion island diagnal also connected 
    private void bfs(int row, int col, char[][] grid, boolean[][] vis){
        vis[row][col] = true;

        int n = grid.length;
        int m = grid[0].length;

        Queue <Pair> q = new LinkedList<Pair>();

        q.add(new Pair(row,col));

        while(!q.isEmpty()){
            int ro = q.peek().first;
            int co = q.peek().second;
            
            q.remove();

            for(int delrow = -1; delrow <= 1; delrow++){
                for(int delcol = -1; delcol <=1; delcol++){

                    int nrow = ro + delrow;
                    int ncol = co + delcol;

                    if(nrow >= 0 && nrow < n && 
                       ncol >= 0 && ncol < m && 
                       !vis[nrow][ncol] && grid[nrow][ncol] == 1){
                            vis[nrow][ncol] = true;
                            q.add(new Pair(nrow,ncol));
                    }
                }
            }

        }
    }
}

