package graph;
import java.util.ArrayList;

public class detectCycleDfs {
    

    public boolean isCycle(ArrayList<ArrayList<Integer>> adjList){
        int v = adjList.size();
        boolean [] vis = new boolean[v];

        for(int i = 0; i < v; i++){
            if(vis[i] == false){
                if(dfs(i,-1,vis,adjList)== true){
                    return true;
                }
            }
        }
        return false;


    }

    private boolean dfs(int node, int parent, boolean[] vis, ArrayList<ArrayList<Integer>> adjList) {
        
        vis[node] = true;

        for(int it : adjList.get(node)){
            if(vis[it] == false){
                if(dfs(it,node,vis,adjList) == true){
                    return true;
                }else if(parent != it) return true;
            }
        }
        return false;
    }
}
 