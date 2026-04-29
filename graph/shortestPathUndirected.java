package sdeSheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class shortestPathUndirected {
    
}
class Solution {
    public int[] shortestPath(int V, int[][] edges, int src) {
        
       ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
       for(int i = 0; i < V; i++){
           adj.add(new ArrayList<>());
       }
       
       for(int i = 0; i < edges.length; i++){
           adj.get(edges[i][0]).add(edges[i][1]);
           adj.get(edges[i][1]).add(edges[i][0]);
       }
       int dist[] = new int[V];
       Arrays.fill(dist,Integer.MAX_VALUE);
       dist[src] = 0;
       Queue<Pair> q = new LinkedList<>();
       q.add(new Pair(src,0));
       
       while(!q.isEmpty()){
           Pair p = q.poll();
           int node = p.first;
           int wt = p.second;
           
           for(int i = 0; i < adj.get(node).size(); i++){
               if(dist[adj.get(node).get(i)] > wt+1){
                   dist[adj.get(node).get(i)] = wt+1;
                   q.add(new Pair(adj.get(node).get(i),wt+1));
               }
           }
       }
       
       for(int i = 0; i < dist.length; i++){
           if(dist[i] == Integer.MAX_VALUE){
               dist[i] = -1;
           }
       }
       return dist;
        
    }
}
class Pair{
    int first;
    int second;
    
    Pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}

