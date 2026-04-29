package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class accountsMerged {
    
}
class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        int n = accounts.size();

        // Disjoint Set where each account index is a node
        DisjointSet ds = new DisjointSet(n);

        // Map each email to the first account index where it appears
        // This helps us detect when two accounts share an email
        HashMap<String, Integer> mapMailNode = new HashMap<>();

        // Step 1: Union accounts that share the same email
        for(int i = 0; i < n; i++){
            // Skip index 0 because it is the account name
            for(int j = 1; j < accounts.get(i).size(); j++){

                String mail = accounts.get(i).get(j);

                // If email is seen first time → map it to current account
                if(!mapMailNode.containsKey(mail)){
                    mapMailNode.put(mail, i);
                }
                // If email already exists → union current account
                // with the account where this email first appeared
                else{
                    ds.unionBySize(i, mapMailNode.get(mail));
                }
            }
        }

        // Step 2: Group emails by their ultimate parent
        // Create n empty lists (one per account index)
        ArrayList<ArrayList<String>> mergedMail = new ArrayList<>();
        for(int i = 0; i < n; i++) 
            mergedMail.add(new ArrayList<>());

        // For each email, find the root account and group under it
        for(Map.Entry<String, Integer> it : mapMailNode.entrySet()){

            String mail = it.getKey();

            // Find ultimate parent of account
            int node = ds.findUPar(it.getValue());

            mergedMail.get(node).add(mail);
        }

        // Step 3: Build final answer
        List<List<String>> ans = new ArrayList<>();

        for(int i = 0; i < n; i++){

            // Skip empty components
            if(mergedMail.get(i).size() == 0) continue;

            // Sort emails lexicographically as required
            Collections.sort(mergedMail.get(i));

            ArrayList<String> temp = new ArrayList<>();

            // Add account name (name of root account)
            temp.add(accounts.get(i).get(0));

            // Add all merged emails
            for(String it : mergedMail.get(i)){
                temp.add(it);
            }

            ans.add(temp);
        }

        return ans;
    }
}