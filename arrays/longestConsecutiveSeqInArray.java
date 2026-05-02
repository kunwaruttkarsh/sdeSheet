import java.util.HashSet;

class Solution {
    public static int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        int longest = 0;
        
        for(int i : set){
            if(set.contains(i-1)) continue;
            else{
                int count = 1;
                int num = i;
                while(set.contains(num+1)){
                    count++;
                    num++;
                }
                longest = Math.max(longest, count);
            }


        }
        return longest;

    }
    public static void main(String[] args) {
        int[] nums = {100,1,25,2,3,4,101,102};
        System.out.println(longestConsecutive(nums));
    }
}