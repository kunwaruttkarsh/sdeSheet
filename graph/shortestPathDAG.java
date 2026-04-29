package sdeSheet.graph;

import java.util.ArrayList;
import java.util.Stack;
class Pair{
    int first;
    int second;

    Pair(int first, int second){
        this.first = first;
        this.second = second;
    }
}



class Solution {
    //using toposort 
     public int[] shortestPath(int V, int E, int[][] edges) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i = 0; i < V; i++){
            adj.add(new ArrayList<Pair>());
        }

        for(int i = 0; i < edges.length; i++){
            int a = edges[i][0];
            int b = edges[i][1];
            int wt = edges[i][2];

            adj.get(a).add(new Pair(b,wt));
        }

        Stack<Integer> st = new Stack<>();
        boolean vis[] = new boolean[V];

        for(int i = 0; i < V; i++){
            if(vis[i] == false){
                topoSort(i,adj,vis,st);
            }
        }

        int weight[] = new int[V];
        for(int i = 0; i < V; i++){
            weight[i] = Integer.MAX_VALUE;
        }
        
        //starting node say 0
        weight[0] = 0;

        while(!st.isEmpty()){
            int node = st.peek();
            st.pop();
            for(int i = 0; i < adj.get(node).size(); i++){
                int v = adj.get(node).get(i).first;
                int wt = adj.get(node).get(i).second;

                if(weight[node] != Integer.MAX_VALUE && weight[node] + wt < weight[v]){
                    weight[v] = weight[node] + wt;
                }
            }
            
        }
        for(int i = 0; i < weight.length; i++){
          if(weight[i] == Integer.MAX_VALUE){
              weight[i] = -1;
          }
        }
        return weight;

    }

     private void topoSort(int node, ArrayList<ArrayList<Pair>> adj, boolean[] vis, Stack<Integer> st) {
        vis[node] = true;
        for(int i = 0; i < adj.get(node).size(); i++){
            int it = adj.get(node).get(i).first;
            if(vis[it] == false){
                topoSort(it, adj, vis, st);
            }
        }
        st.push(node);
     }
}


public class shortestPathDAG {
}
