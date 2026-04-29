package sdeSheet.graph;

import java.util.ArrayList;

public class noOfProvinces {
    
}
// class Solution {


//     public static void dfs(ArrayList<ArrayList<Integer>> adjList, int[] vis, int a){
//         vis[a] = 1;
//         for(Integer it : adjList.get(a)){
//             if(vis[it] == 0 ){
//                 dfs(adjList,vis,it);
//             }
//         }
//     }

//     public int findCircleNum(int[][] isConnected) {
       
//        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
//        int v = isConnected.length;

//        for(int i = 0; i < v; i++){
//         adjList.add(new ArrayList<Integer>());
//        }
    
//        for(int i = 0; i < v; i++){
//         for(int j = 0; j < v; j++){
//             if(isConnected[i][j] == 1 && i!=j){
//                 adjList.get(i).add(j);
//                 adjList.get(j).add(i);
//             }
//         }
//        }

//        int[] vis = new int[v];
//        int count = 0;

//        for(int i = 0; i < v; i++){
//         if(vis[i] == 0){
//             count++;
//             dfs(adjList,vis,i);
//         }
//        }

//     return count;
    
//     }
// }

// this is still the optimised solution for this question
class Solution {

    void dfs(int[][] isConnected, int[] vis, int city) {
        vis[city] = 1;
        for (int j = 0; j < isConnected.length; j++) {
            if (isConnected[city][j] == 1 && vis[j] == 0) {
                dfs(isConnected, vis, j);
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] vis = new int[n];
        int provinces = 0;

        for (int i = 0; i < n; i++) {
            if (vis[i] == 0) {
                provinces++;
                dfs(isConnected, vis, i);
            }
        }
        return provinces;
    }
}


class Solution1 {

// disjoint set solution
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        DisjointSet ds = new DisjointSet(n);

        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                if(isConnected[i][j] == 1){
                    ds.unionBySize(i,j);
                }
            }
        }
        int provinces = 0;
        for(int i = 0; i < n; i++ ){
            if(ds.parent.get(i) == i){
                provinces++;
            }
        }

        return provinces;
        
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
        if(node == parent.get(node)){
            return node;
        }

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
