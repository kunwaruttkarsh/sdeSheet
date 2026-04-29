package graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class bfs {

    public static void main(String[] args) {
        
    }

    public ArrayList<Integer> bfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj){
        boolean[] vis = new boolean[V];
        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> bfs  = new ArrayList<>();

        q.add(0);
        vis[0] = true;

        while(!q.isEmpty()){
            int curr = q.poll();
            bfs.add(curr);
             
            for(int it : adj.get(curr)){
               if(vis[it] == false){
                vis[it] = true;
                q.add(it);
               }
            }

        }
        return bfs;
    }
    
}
