package graph;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class dijkstraPriorityQ {

    //dijkstra doesnt work for negative weight(infinite loop) and cycle , 
    // also it is greedy first it does not count that the same path can get smaller
    // O(n) = elogv
   


    public int[] dijkstra(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj, int S) {

        int[] dist = new int[V];

        for(int i = 0; i < V; i++){
            dist[i] = Integer.MAX_VALUE;
        }

        dist[S] = 0;

        PriorityQueue<Pair> q = new PriorityQueue<>(
            (x, y) -> x.distance - y.distance
        );

        q.add(new Pair(0, S));

        while(!q.isEmpty()){

            Pair p = q.poll();
            int distance = p.distance;
            int node = p.node;

            if(distance > dist[node]) continue;

            for(ArrayList<Integer> it : adj.get(node)){
                int adjNode = it.get(0);
                int weight = it.get(1);

                int newDist = distance + weight;

                if(newDist < dist[adjNode]){
                    dist[adjNode] = newDist;
                    q.add(new Pair(newDist, adjNode));
                }
            }
        }
        return dist;
    }
}

class Pair{
    int distance;
    int node;

    Pair(int distance, int node){
        this.distance = distance;
        this.node = node;
    }
}