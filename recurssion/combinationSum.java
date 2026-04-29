import java.util.ArrayList;
import java.util.List;

class solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        ArrayList<Integer> resArray = new ArrayList<>();
        selector(candidates, target, 0, resArray, result);
        return result;
    }

    public void selector(int[] candidates, int tar, int index, ArrayList<Integer> resArray, List<List<Integer>> result) {
        if (tar == 0) {
            result.add(new ArrayList<>(resArray));
            return;
        }
        if (tar < 0 || index == candidates.length) {
            return;
        }

        resArray.add(candidates[index]);
        selector(candidates, tar - candidates[index], index, resArray, result);
        resArray.remove(resArray.size() - 1);

       
        selector(candidates, tar, index + 1, resArray, result);
    }

}
class Solution2 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(candidates, 0, new ArrayList<>(), ans, target);
        return ans;
    }

    private void helper(int[] candidates, int index, List<Integer> combination, List<List<Integer>> ans, int target){
       if(index == candidates.length){
        if(target == 0 ){
            ans.add(new ArrayList<>(combination));
        }
        return;
       }

       if(candidates[index] <= target){
         combination.add(candidates[index]);
         helper(candidates, index, combination, ans, target - candidates[index]);
         combination.remove(combination.size() - 1);
        }

       helper(candidates, index+1, combination, ans, target);

    }
}