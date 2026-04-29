package graph;

import java.util.ArrayList;
import java.util.HashSet;

public class makeLargestIsland {
    
}
class Solution {
     private boolean isSafe(int row, int col, int n){
        return row >= 0 && row < n && col >= 0 && col < n;
    }


    public int largestIsland(int[][] grid) {
        int n = grid.length;
        DisjointSet ds = new DisjointSet(n*n);

        int[] dr = {-1,0,1,0};
        int[] dc = {0,1,0,-1};

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){

                if(grid[i][j] == 0) continue;
                int node = i * n + j;

                for(int k = 0; k < 4; k++){

                    int row = i + dr[k];
                    int col = j + dc[k];

                    if(isSafe(row,col,n) && grid[row][col] == 1){
                        
                            int adjNode = row*n +col;
                            ds.unionBySize(node, adjNode);
                        
                    }
                }



            }
        }

        int maxSize = 0;
        for(int i : ds.size){
            maxSize = Math.max(i, maxSize);
        }

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(grid[i][j] == 1) continue;

                HashSet<Integer> set = new HashSet<>();

                for(int k = 0; k < 4; k++){

                    int row = i + dr[k];
                    int col = j + dc[k];

                    if(isSafe(row, col, n) && grid[row][col] == 1){
                       
                            int adjNode = row*n + col;
                            set.add(ds.findUPar(adjNode));
                        
                    }
                }

                int size = 1;
                  for(Integer parent : set){
                    size += ds.size.get(parent);
                }


                maxSize = Math.max(maxSize, size);
            }
        }
        return maxSize;


    }
   
}

class DisjointSet{
    ArrayList<Integer> parent = new ArrayList<>();
    ArrayList<Integer> size = new ArrayList<>();

    public DisjointSet(int n ){
        for(int i = 0; i < n; i++){
            parent.add(i);
            size.add(1);
        }
    }

    public int findUPar(int node){
        if(node == parent.get(node)) return node;

        int ulp = findUPar(parent.get(node));
        parent.set(node, ulp);
        return parent.get(node);
    }

    public void unionBySize(int u, int v){
        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);

        if(ulp_u == ulp_v) return;

        if(size.get(ulp_u) < size.get(ulp_v)){
            parent.set(ulp_u, ulp_v);
            size.set(ulp_v, size.get(ulp_u)+size.get(ulp_v));
        }else{
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u)+size.get(ulp_v));
        }
        
    }

}