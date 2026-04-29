package graph;

import java.util.ArrayList;
import java.util.List;

public class noOfIslands2 {
    
}


class Solution {

    public List<Integer> numOfIslands(int rows, int cols, int[][] operators) {
        
        DisjointSet ds = new DisjointSet(rows*cols);
        int[][] vis = new int[rows][cols];
        
        int[] dr = {-1,0,1,0};
        int[] dc = {0,1,0,-1};
        
        int count = 0;
        
        List<Integer> islands = new ArrayList<>();
         
        for(int i = 0; i < operators.length; i++){
            int row = operators[i][0];
            int col = operators[i][1];
            
            if(vis[row][col] == 1){
                islands.add(count);
                continue;
            }
            
            count++;
            vis[row][col] = 1;
            
            for(int j = 0; j < 4; j++){
                int nrow = row + dr[j];
                int ncol = col + dc[j];
                
                if(isSafe(rows, cols, nrow, ncol)){
                    if(vis[nrow][ncol] == 1){
                        int node = row*cols + col;
                        int adjNode = nrow*cols +ncol;
                        
                        if(ds.findUPar(node) != ds.findUPar(adjNode)){
                            count--;
                            ds.unionBySize(node, adjNode);
                        }
                    }
                }
            }
            
            islands.add(count);
            
        }
        return islands;
    }
    
    public boolean isSafe(int n, int m, int row, int col){
        return row >= 0 && row < n && col >= 0 && col < m;
    }
}
class DisjointSet{
    ArrayList<Integer> parent = new ArrayList<>();
    ArrayList<Integer> size = new ArrayList<>();
    
    public DisjointSet(int n){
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
            size.set(ulp_v, size.get(ulp_u) + size.get(ulp_v));
        }else{
            parent.set(ulp_v, ulp_u);
            size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
        }
    }
    
}
