package sdeSheet.graph;

public class floydWarshal {
    //to find shortest path from every node to every other node 
    //to detect negative cycle 
    //directed graph, undirected can be converted to directed graph
    //o(n) = v^3


    public int[][] floydWarshal(int[][] edges, int V){
        int [][] cost = new int [V][V];
        for(int i = 0; i < V; i++){
            for(int j = 0; j < V; j++){
                if(i==j){
                    cost[i][j] = 0;
                }else{
                    cost[i][j] = (int)1e9;
                }
            }
        }

        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            cost[u][v] = w;
        }

        for(int via = 0; via < V; via++){
            for(int i = 0; i < V; i++){
                for(int j = 0; j < V; j++){
                    if(cost[i][via] != 1e9 && cost[via][j] != 1e9){
                        cost[i][j] = Math.min(cost[i][j], 
                                              cost[i][via] + cost[via][j]);
                    }
                }
            }
        }
        // to detect negative cycle
        for(int i = 0; i < V; i++){
           if(cost[i][i] < 0){
               System.out.println("Negative cycle exists");
           }
        }


        return cost;
    }
    
}
