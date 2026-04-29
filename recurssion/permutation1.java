import java.util.ArrayList;
import java.util.List;

class Solution {
    private void recursion(int[] nums, List<List<Integer>> ans, List<Integer> ds, boolean[] mark ){
     if (ds.size() == nums.length){
         ans.add(new ArrayList<>(ds));
         return;
         }
 
     for(int i = 0 ; i < nums.length ; i++){
         if(mark[i]==false){
             mark[i]=true;
             ds.add(nums[i]);
             recursion(nums,ans,ds,mark);
             ds.remove(ds.size() - 1);
             mark[i]=false;
         }
     }
 
 
    }
 
 
 
     public List<List<Integer>> permute(int[] nums) {
         List<List<Integer>> ans = new ArrayList<>();
         List<Integer> ds = new ArrayList<>();
         boolean[] mark = new boolean[nums.length];
         recursion(nums,ans,ds,mark);
         return ans;
 
     }
 }