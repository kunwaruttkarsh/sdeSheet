package graph;

import java.util.ArrayList;

public class dfs {
    public static void main(String[] args) {
        
    }
    public static void dfsTravesal(int node, ArrayList<ArrayList<Integer>> adjList, int vis[]){
        System.out.println(node);
        vis[node] = 1;
        for(Integer it: adjList.get(node)){
            if(vis[it] == 0){
               
                dfsTravesal(it,adjList,vis);
            }
        }
    }
    
}
