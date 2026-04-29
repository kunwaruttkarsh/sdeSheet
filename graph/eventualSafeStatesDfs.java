package sdeSheet.graph;

import java.util.ArrayList;
import java.util.List;

public class eventualSafeStatesDfs {
    
}
class Solution{
    List<Integer> eventualSafeNodes(int v, List<List<Integer>> adj){
        int vis[] = new int[v];
        int pathVis[] = new int[v];
        int check[] = new int[v];

        for(int i = 0; i < v; i++){
            if(vis[i] == 0 ){
                dfsCheck(i, adj, vis, pathVis, check);
            }
        }
        List<Integer> safeNodes = new ArrayList<>();
        for(int i = 0; i < v; i++){
            if(check[i] == 1) safeNodes.add(i);
        }
        return safeNodes;

    }

    private boolean dfsCheck(int node, List<List<Integer>> adj, int[] vis, int[] pathVis, int[] check) {

        vis[node] = 1;
        pathVis[node] = 1;
        check[node] = 0;

        for(int it : adj.get(node)){
            if(vis[it] == 0){
                if(dfsCheck(it, adj, vis, pathVis, check) == true)
                    return true;
            }else if(pathVis[it]==1){
                return true;
            }
        }
        check[node] = 1;
        pathVis[node] = 0;
        return false;
        
        
    }

   
}