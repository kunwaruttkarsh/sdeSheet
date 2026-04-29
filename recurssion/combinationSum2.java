import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(candidates);
        findTarget(candidates, ans, new ArrayList<>(), target, 0);
        return ans;
    }

    public void findTarget(int[] candidates, List<List<Integer>> ans, List<Integer> ds, int target, int index) {
        if (target == 0) {
            ans.add(new ArrayList<>(ds));
            return;
        }
        if (target < 0 || index == candidates.length) {
            return;
        }
        for (int i = index; i < candidates.length; i++) {
            if (i > index && candidates[i] == candidates[i - 1]) {
                continue;
            }
            ds.add(candidates[i]);
            findTarget(candidates, ans, ds, target - candidates[i], i + 1);
            ds.remove(ds.size() - 1);
        }
    }
}
