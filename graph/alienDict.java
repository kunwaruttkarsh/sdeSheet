package graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class alienDict {
    
}


class Solution {
    public String findOrder(String[] words) {

        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < 26; i++){
            adj.add(new ArrayList<>());
        }

        boolean[] exists = new boolean[26];

        // mark existing characters
        for(String word : words){
            for(char ch : word.toCharArray()){
                exists[ch-'a'] = true;
            }
        }

        // build graph
        for(int i = 0; i < words.length-1; i++){
            String s1 = words[i];
            String s2 = words[i+1];

            // INVALID PREFIX CASE
            if(s1.length() > s2.length() && s1.startsWith(s2))
                return "";

            int len  = Math.min(s1.length(),s2.length());
            for(int j = 0; j < len; j++){
                if(s1.charAt(j) != s2.charAt(j)){
                    adj.get(s1.charAt(j)-'a').add(s2.charAt(j)-'a');
                    break;
                }
            }
        }

        List<Integer> topo = topoSort(adj, exists);

        int count = 0;
        for(int i = 0; i < 26; i++)
            if(exists[i]) count++;

        // CYCLE CHECK
        if(topo.size() != count)
            return "";

        String ans = "";
        for(int it : topo){
            ans += (char)(it+'a');
        }
        return ans;
    }

    public List<Integer> topoSort(List<List<Integer>> adj, boolean[] exists){

        int v = 26;
        int indegree[] = new int[v];

        for(int i = 0; i < v; i++){
            for(int it : adj.get(i)){
                indegree[it]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < v; i++){
            if(exists[i] && indegree[i] == 0){
                q.add(i);
            }
        }

        List<Integer> topo = new ArrayList<>();

        while(!q.isEmpty()){
            int node = q.poll();
            topo.add(node);

            for(int it : adj.get(node)){
                indegree[it]--;
                if(indegree[it] == 0)
                    q.add(it);
            }
        }
        return topo;
    }
}
