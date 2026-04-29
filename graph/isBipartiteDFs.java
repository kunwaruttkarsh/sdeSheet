package sdeSheet.graph;

import java.util.Arrays;


public class isBipartiteDFs {
    
}
class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);

        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!dfs(i, 0, color, graph)) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean dfs(int node, int currColor, int[] color, int[][] graph) {
        color[node] = currColor;

        for (int adj : graph[node]) {
            if (color[adj] == -1) {
                if (!dfs(adj, 1 - currColor, color, graph)) {
                    return false;
                }
            } else if (color[adj] == currColor) {
                return false;
            }
        }
        return true;
    }
}

