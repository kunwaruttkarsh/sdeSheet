import java.util.*;
public class threeSum {
    
}
// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {
//         Arrays.sort(nums);
//         List<List<Integer>> result = new ArrayList<>();
//         Set<List<Integer>> ans = new HashSet<>();
//         int sum = 0;
//         int i,j,k;
//         for ( i = 0 ; i < nums.length-2; i++){
//             sum=0;
//              sum -= nums[i];
//              j = i+1;
//              k= nums.length-1;
//              while(j<k){
//                 if(sum==(nums[j]+nums[k])){
//                     List <Integer> temp = new ArrayList<Integer>();
//                     temp.add(nums[i]);
//                     temp.add(nums[j]);
//                     temp.add(nums[k]);
                    
//                     ans.add(temp);
//                     j++;
//                     k--;
                 
//                  }else if (sum >(nums[j]+nums[k]) ){
//                     j++;
//                 }else{
//                     k--;
//                     }
//                 }
                

//              }
//               result.addAll(ans);
        
//            return result;
//     }
// }



class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums); 
        List<List<Integer>> result = new ArrayList<>();
        
        for (int i = 0; i < nums.length - 2; i++) {
         
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            
            int sum = -nums[i];
            int j = i + 1;
            int k = nums.length - 1;
            
            while (j < k) {
                if (sum == (nums[j] + nums[k])) {
                    result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    
                   
                    while (j < k && nums[j] == nums[j + 1]) j++;
                    while (j < k && nums[k] == nums[k - 1]) k--;
                    
                    j++;
                    k--;
                } else if (sum > (nums[j] + nums[k])) {
                    j++;
                } else {
                    k--;
                }
            }
        }
        
        return result;
    }
}

