package graph;

import java.util.ArrayList;

//using dfs 
public class detectCycleDirected {

   public boolean isCyclic(int v, ArrayList<ArrayList<Integer>> adj){

    boolean[] vis = new boolean[v];
    boolean[] pathVis = new boolean[v];

    for(int i = 0; i < v; i++){
        if(vis[i] == false){
            if(dfs(i,adj,vis,pathVis)==true)
                return true;
        }
    }
    return false;
   }

   private boolean dfs(int i, ArrayList<ArrayList<Integer>> adj, boolean[] vis, boolean[] pathVis) {
      
    vis[i] = true;
    pathVis[i] = true;

    for(int it : adj.get(i)){
        if(vis[it] == false){
            if(dfs(it,adj,vis,pathVis)==true) return true;
        }else if(pathVis[i] == true){
            return true;
        }

       
    }
     pathVis[i] = false;
        return false;

   }

   
    
}



