package graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class detectCycleTopoSort {
     boolean isCyclic(int v, int [][]adj){
       int indegree[] = new int[v];
       for(int i = 0; i < v; i++){
        for(int it : adj[i]){
            indegree[it]++;
        }
       }

       Queue <Integer> q = new LinkedList<>();
       for(int i = 0; i < v; i++){
        if(indegree[i] == 0){
            q.add(i);
        }
       }
       List<Integer> topo = new ArrayList<>();
       while(!q.isEmpty()){
        int node = q.poll();

        topo.add(node);

        for(int it : adj[node]){
            indegree[it]--;
            if(indegree[it] == 0) q.add(it);
        }
       }
       if(topo.size() == v ) return false;
       return true;
       
    }
}
