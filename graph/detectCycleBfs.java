package graph;

import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayList;

public class detectCycleBfs {
     boolean detectCycle(ArrayList<ArrayList<Integer>> adjList){

        int v = adjList.size();
        boolean[] vis = new boolean[v];

        for(int i = 0; i < v; i++){
            if(vis[i]==false){
                return bfs(i,vis,adjList);
            }
        }
        return false;


    }

    boolean bfs(int i, boolean[] vis,ArrayList<ArrayList<Integer>> adjList){

        vis[i] = true;
        Queue <Pair> q = new LinkedList<>();
        q.add(new Pair(i,-1));

        while(!q.isEmpty()){
            Pair p = q.poll();
            int node = p.node;
            int parent = p.parent;

            for(int adj : adjList.get(i)){
                if(vis[adj]==false){
                    vis[adj] = true;
                    q.add(new Pair(adj, node));
                }else if(parent != adj){
                    return true;
                }
            }
           
        }
        
          return false;
    }
    
}

class Pair{
    int node;
    int parent;

    public Pair(int node, int parent){
        this.node = node;
        this.parent = parent;
    }

}

