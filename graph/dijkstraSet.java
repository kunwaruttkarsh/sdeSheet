package graph;

import java.util.*;

public class dijkstraSet {

    public int[] dijkstra(int V, ArrayList<ArrayList<ArrayList<Integer>>> adj, int S) {

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        TreeSet<Pair> set = new TreeSet<>();

        dist[S] = 0;
        set.add(new Pair(0, S));

        while(!set.isEmpty()){

            Pair p = set.pollFirst();
            int node = p.node;
            int distance = p.distance;

            for(ArrayList<Integer> it : adj.get(node)){

                int adjNode = it.get(0);
                int weight = it.get(1);

                if(distance + weight < dist[adjNode]){

                    // Remove old entry if exists
                    if(dist[adjNode] != Integer.MAX_VALUE){
                        set.remove(new Pair(dist[adjNode], adjNode));
                    }

                    dist[adjNode] = distance + weight;
                    set.add(new Pair(dist[adjNode], adjNode));
                }
            }
        }
        return dist;
    }
}

class Pair implements Comparable<Pair>{

    int distance;
    int node;

    Pair(int distance, int node){
        this.distance = distance;
        this.node = node;
    }

    public int compareTo(Pair p){
        if(this.distance == p.distance)
            return this.node - p.node;
        return this.distance - p.distance;
    }
}