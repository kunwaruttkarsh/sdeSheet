package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Edge implements Comparable<Edge>{
    int src;
    int dest;
    int weight;

    public Edge(int src, int dest, int weight){
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge compareEdge) {
       return Integer.compare(this.weight,  compareEdge.weight);
    }
    
}
public class kruskalAlgo {

    static int spanningTree(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj){
 
        List<Edge> edges = new ArrayList<Edge>();

        for(int i = 0; i < V; i++){
            for(int j = 0; j < adj.get(i).size(); j++){
                int node = i;
                int adjNode = adj.get(i).get(j).get(0);
                int wt = adj.get(i).get(j).get(1);

                Edge temp = new Edge(node,adjNode, wt);
                edges.add(temp);
            
            }
        }

        DisjointSet ds = new DisjointSet(V);

        Collections.sort(edges);

        int mstWt = 0;
        
        for(int i = 0; i < edges.size(); i++){
            int wt = edges.get(i).weight;
            int u = edges.get(i).src;
            int v = edges.get(i).dest;

            if(ds.findUPar(u) != ds.findUPar(v)){
                mstWt =+ wt;
                ds.unionBySize(u, v);
            }
        }

        return mstWt;
        
    }

    
}
/*kruskal algo is used to find min spanning tree
1. sort all edges acc to weigth
2.
*/
/*
class Solution {
    public int spanningTree(int V, int[][] edges) {
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();
        for(int i = 0; i < V; i++) adj.add(new ArrayList<>());
        
        for(int i = 0; i < edges.length; i++){
            ArrayList<Integer> temp = new ArrayList<>();
            temp.add(edges[i][1]);
            temp.add(edges[i][2]);
            adj.get(edges[i][0]).add(temp);
            
            ArrayList<Integer> temp1 = new ArrayList<>();
            temp1.add(edges[i][0]);
            temp1.add(edges[i][2]);
            adj.get(edges[i][1]).add(temp1);
            
        }
        
         List<Edge> allEdges = new ArrayList<Edge>();

        for(int i = 0; i < V; i++){
            for(int j = 0; j < adj.get(i).size(); j++){
                int node = i;
                int adjNode = adj.get(i).get(j).get(0);
                int wt = adj.get(i).get(j).get(1);

                Edge temp = new Edge(node,adjNode, wt);
                allEdges.add(temp);
            
            }
        }

        DisjointSet ds = new DisjointSet(V);

        Collections.sort(allEdges);

        int mstWt = 0;
        
        for(int i = 0; i < allEdges.size(); i++){
            int wt = allEdges.get(i).weight;
            int u = allEdges.get(i).src;
            int v = allEdges.get(i).dest;

            if(ds.findUPar(u) != ds.findUPar(v)){
                mstWt += wt;
                ds.unionBySize(u, v);
            }
        }

        return mstWt;
        
        
        
    }
}
class Edge implements Comparable<Edge>{
    int src;
    int dest;
    int weight;

    public Edge(int src, int dest, int weight){
        this.src = src;
        this.dest = dest;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge compareEdge) {
       return Integer.compare(this.weight,  compareEdge.weight);
    }
    
}
class DisjointSet {
    ArrayList<Integer> rank = new ArrayList<>();
    ArrayList<Integer> size = new ArrayList<>();
    ArrayList<Integer> parent = new ArrayList<>();
    
    public DisjointSet(int n){
        for(int i = 0; i < n; i ++){
            rank.add(0);
            parent.add(i);
            size.add(1);
        }   
    }
     public int findUPar(int node){
            if(parent.get(node) == node){
                return node;
            }
            int ulp = findUPar(parent.get(node));
            parent.set(node, ulp);
            return parent.get(node);
        }

        public void unionByRank(int u, int v){
            int ulp_u = findUPar(u);
            int ulp_v = findUPar(v);

            if(ulp_u == ulp_v) return;

            if(rank.get(ulp_u) > rank.get(ulp_v)){
                parent.set(ulp_v, ulp_u);

            }else if(rank.get(ulp_u) < rank.get(ulp_v)){
                parent.set(ulp_u, ulp_v);

            }else{
                parent.set(ulp_v,ulp_u);
                int rankU = rank.get(ulp_u);
                rank.set(ulp_u, rankU + 1);
            }
        }

        public void unionBySize(int u, int v){
            int ulp_u = findUPar(u);
            int ulp_v = findUPar(v);

            if(ulp_u == ulp_v) return;

            if(size.get(ulp_u) < size.get(ulp_v)){
                parent.set(ulp_u, ulp_v);
                size.set(ulp_v, size.get(ulp_u) + size.get(ulp_v));

            }else{
                parent.set(ulp_v,ulp_u);
                size.set(ulp_u, size.get(ulp_u) + size.get(ulp_v));
            }
        }
    
}

 */