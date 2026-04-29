import java.util.ArrayList;
import java.util.List;

public class majorityElement2 {
    
}

class Solution {

    //moores voting algo;
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        List<Integer> ans = new ArrayList<>();
        if(n == 0) return ans;
        if(n == 1){
          ans.add(nums[0]);
          return ans;
        }
        
        int a = nums[0], b = nums[1], bCount = 0, aCount = 0;

        for(int num : nums){
            if(a == num){
                aCount++;
            }else if(b == num){
                bCount++;
            }else if(aCount == 0){
                a = num;
                aCount = 1;
            }else if(bCount == 0){
                b = num;
                bCount = 1;
            }else{
                aCount--;
                bCount--;
            }
        }

        if(a == b){
            if(isValid(a, nums)){
                ans.add(a);
            }
        }

        if(a != b){
            if(isValid(a,nums)){
                ans.add(a);
            }
            if(isValid(b,nums)){
                ans.add(b);
            }
        }

        return ans;



    }

    boolean isValid(int a, int[] nums){
        int n = nums.length;
        int count = 0;

        for(int num : nums){
            if(a == num){
                count++;
            }
        }

        return (count > n/3);
    }
}
