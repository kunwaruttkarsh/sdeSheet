package sdeSheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class findTheCity {
    
}
class Solution {
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        //can floyd warshal but will do with better complexity using dijkstra since weights are non negative

        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){ 
            adj.add(new ArrayList<>());
            }

        for(int[] edge : edges){
            adj.get(edge[0]).add(new Pair(edge[1], edge[2]));
            adj.get(edge[1]).add(new Pair(edge[0], edge[2]));
        }

        int minReachable = Integer.MAX_VALUE;
        int resultCity = -1;

        for(int src = 0; src < n; src++){
            int[] dist = new int[n];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[src] = 0;

            PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> Integer.compare(x.first, y.first));
            pq.add(new Pair(0, src));

            while(!pq.isEmpty()){
                Pair p = pq.poll();
                int dis = p.first;
                int node = p.second;

                if(dis > dist[node] || dis > distanceThreshold) continue;


                for(Pair it : adj.get(node)){
                    int adjNode = it.first;
                    int weight = it.second;
                    
                    int d = dis + weight;

                    if(d < dist[adjNode]){
                        dist[adjNode] = d;
                        pq.add(new Pair(d, adjNode));

                    }
                }
            }
            int count = 0;
            for(int i = 0; i < n; i++){
                if(i != src && dist[i] <= distanceThreshold) count++;
            }
            
            if(count <= minReachable){
                minReachable = count;
                resultCity = src;
            }
        }
        return resultCity;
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