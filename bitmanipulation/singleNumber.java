package bitmanipulation;

public class singleNumber {
    public static void main(String[] args) {
        int[] nums = {2,2,1,1,6,4,4};
        int single = singleNumber(nums);
        System.out.println(single);

    }

    public static int singleNumber(int[] nums){
        int xor = 0;
        for(int num : nums){
            xor ^= num;
        }
        return xor;
         
    }
}

