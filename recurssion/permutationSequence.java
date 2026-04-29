import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class permutationSequence {
    
}
class Solution {
    public String getPermutation(int n, int k) {
        List<String> permutations = new ArrayList<>();
        boolean[] used = new boolean[n + 1];
        
        backtrack(n, new StringBuilder(), used, permutations);
        
        Collections.sort(permutations); 
        
        return permutations.get(k - 1);
    }

    private void backtrack(int n, StringBuilder path, boolean[] used, List<String> permutations) {
        if (path.length() == n) {
            permutations.add(path.toString());
            return;
        }

        for (int i = 1; i <= n; i++) {
            if (used[i]) continue;

            used[i] = true;
            path.append(i);

            backtrack(n, path, used, permutations);

            path.deleteCharAt(path.length() - 1);
            used[i] = false;
        }
    }


}


class Solution2 {

    // think of how many permutations
    //calculate permutations afer taking oe digit 
    public String getPermutation(int n, int k) {
     
     //stores factorial of n-1;
     int fact = 1;
     ArrayList<Integer> numbers = new ArrayList<>();

     for(int i = 1; i < n; i++){
        fact *= i;
        numbers.add(i);
     }  

     numbers.add(n);
     k = k-1;

     String ans = "";

     while(true){
         ans = ans + numbers.get(k/fact);
         numbers.remove(k/fact);

         if(numbers.size() == 0){
            break;
         }

         k = k%fact;
         fact = fact/numbers.size();
     }

     return ans;
    }
}