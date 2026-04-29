package graph;

import java.util.Arrays;

public class bellmanFord {
    //shortest path for negative weights also
    // in directed graphs only
    
    //v-1 iterration of each edge to find smallest weight
    // 1 iterration to detect negative cycle
    // O(n) = e*v

    public int[] bellmanFord(int[][] edges, int V, int src){
        int[] dist = new int[V];
        Arrays.fill(dist,(int)1e9);
        dist[src] = 0;

        for(int i = 0; i < V-1; i++){
            for(int[] edge : edges){
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if(dist[u] + w < dist[v] && dist[u] != 1e9){
                    dist[v] = dist[u] + w;
                }
            }
        }

        for(int[] edge : edges){
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if(dist[u] + w < dist[v] && dist[u] != 1e9){
                   return new int [-1];
                }
            }

            return dist;

         
        
    }

    
}
