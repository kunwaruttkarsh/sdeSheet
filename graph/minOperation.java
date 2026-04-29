package graph;

import java.util.ArrayList;

public class minOperation {
    
}
class Solution {

    public int Solve(int n, int[][] edge) {
        if(edge.length < n-1) return -1;
        
        DisjointSet ds = new DisjointSet(n);
        for(int i = 0; i < edge.length; i++){
            ds.unionBySize(edge[i][0], edge[i][1]);
        }
        
        int components = 0;
        for(int i = 0; i < n; i++){
            if(i == ds.parent.get(i)){
                components++;
            }
        }
        int operation = components-1;
        
        return operation;
        
    }
}

class DisjointSet{
    ArrayList<Integer> parent = new ArrayList<>();
    ArrayList<Integer> size = new ArrayList<>();
    
    public DisjointSet(int n){
        for(int i = 0; i < n; i++){
            size.add(1);
            parent.add(i);
        }
    }
    
    public int findUPar(int node){
        if(node == parent.get(node)){
            return node;
        }
        
        int ulp = findUPar(parent.get(node));
        parent.set(node,ulp);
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