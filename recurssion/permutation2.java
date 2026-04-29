import java.util.*;
import java.util.ArrayList;
public class permutation2 {
    
}
class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        Arrays.fill(used, false);
        helper(nums, used, new ArrayList<>(), ans);
        return new ArrayList<>(ans);
    }

    private void helper(int[] nums, boolean[] used, List<Integer> permutation, List<List<Integer>> ans){
        if(permutation.size() == nums.length){
            ans.add(new ArrayList<>(permutation));
            return;
        }

        for(int i = 0; i < nums.length; i++){

            if(i>0 && nums[i] == nums[i-1] && !used[i-1]) continue;
            if(!used[i]){
                permutation.add(nums[i]);
                used[i] = true;
                helper(nums, used, permutation, ans);
                used[i] = false;
                permutation.remove(permutation.size()-1);
            }
        }
    }
}