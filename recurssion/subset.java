import java.util.ArrayList;
import java.util.List;


class Solution {
    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> ans = new ArrayList<>();
       List<Integer> ds = new ArrayList<>() ;
       findSubset(nums,ans,ds,0);
       return ans;
       }

         public void findSubset(int[] nums, List<List<Integer>> ans, List<Integer> ds, int index) {
        ans.add(new ArrayList<>(ds));
        for (int i = index; i < nums.length; i++) {
            ds.add(nums[i]);
            findSubset(nums, ans, ds, i + 1);
            ds.remove(ds.size() - 1);
        }
    }
}

class Solution2 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        recursion(nums, ans, subset, 0);
        return ans;
    }

    void recursion(int[] nums, List<List<Integer>> ans, List<Integer> subset, int index){
        if(index == nums.length){
            ans.add(new ArrayList<>(subset));
            return;
        }

        recursion(nums, ans, subset, index+1);

        subset.add(nums[index]);
        recursion(nums, ans, subset, index+1);

        subset.remove(subset.size()-1);
    }
}