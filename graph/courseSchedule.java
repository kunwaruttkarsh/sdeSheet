package graph;

import java.util.ArrayList;

public class courseSchedule {
    
}

//little example of detect cycle in directed graph

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            adjList.add(new ArrayList<Integer>());
        }

        int n = prerequisites.length;

        for(int i = 0; i < n; i++){
            adjList.get(prerequisites[i][0]).add(prerequisites[i][1]);
        }
        
        boolean vis[] = new boolean[numCourses];
        boolean pathVis[] = new boolean[numCourses];

        for(int i = 0; i < numCourses; i++){
           if(vis[i]==false){
            if(dfs(i, pathVis, vis, adjList)==false) return false;
           }
        }
        return true;
    }

    private boolean dfs(int node, boolean[] pathVis, boolean[] vis, ArrayList<ArrayList<Integer>> adjList){
        vis[node] = true;
        pathVis[node] = true;
        for(int it : adjList.get(node)){
            if(vis[it]==false){
                if(dfs(it,pathVis,vis,adjList)==false) return false;
            }else if(pathVis[it]){
                return false;
            }
        }
        pathVis[node] = false;
        return true;
    }
}