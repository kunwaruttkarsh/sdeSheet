
import java.util.ArrayList;

public class kSumSubsequent {
    public static void main(String[] args) {
         int [] nums = {1,2,1,4,5};
        int n = nums.length;
        ArrayList<Integer> subs = new ArrayList<>(); 
        int sum = 0; 
        int k = 4; 

        print(nums, n, subs, 0, k, sum);

    }
     static void print(int[] nums, int n, ArrayList<Integer> subs, int i,int k, int sum ) {
       
        if(i>=n){
            if(sum==k){
                for(int elem : subs){
                    System.out.print(elem+"  ");
                }
                System.out.println();
                return;
            }
        }
       
       //adds up the current index element 
        subs.add(nums[i]);
        sum = sum + nums[i];
        print(nums, n, subs,i+1,k,sum);

        //remove last added element 
        subs.remove(subs.size() - 1);
        sum = sum - nums[i];
        print(nums, n, subs, i + 1,k,sum);
    }
}
