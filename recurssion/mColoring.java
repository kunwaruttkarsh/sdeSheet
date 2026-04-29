public class mColoring {
    
}
class Solution {
    boolean graphColoring(int v, int[][] edges, int m) {
       
      int[][] graph = new int[v][v];

  
    for (int[] edge : edges) {
        int u = edge[0];
        int w = edge[1];
        graph[u][w] = 1;
        graph[w][u] = 1;
    }

       int[] color = new int[v];
       if(solve(0, graph, color, m, v)) return true;
       return false;
        
    }
    
    private boolean solve(int node, int[][] graph, int[] color, int m, int v){
        if(node == v) return true;
        
        for(int i = 1; i <= m; i++){
            if(isSafe(node, i, graph, color, v)){
                color[node] = i;
                if(solve(node+1, graph, color, m, v)) return true;
                color[node] = 0;
            }
        }
        return false;
    }
    
    private boolean isSafe(int node, int c, int[][] graph, int[] color, int v){
        
        for(int i = 0; i < v; i++){
            if(graph[node][i] == 1 && color[i] == c){
                return false;
            } 
        }
        return true;
        
    }
}