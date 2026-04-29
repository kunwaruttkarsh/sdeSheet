


import java.util.ArrayList;

public class printSubsequent {

    
    public static void main(String[] args) {
        int [] nums = {1,2,1,4,5};
        int n = nums.length;
        ArrayList<Integer> subs = new ArrayList<>(); 

        print(nums, n, subs, 0);

    }
     static void print(int[] nums, int n, ArrayList<Integer> subs, int i) {
        if(i>=n){
            for(int elem : subs){
                System.out.print(elem+"  ");
            }
            System.out.println();
            return;
        }
        subs.add(nums[i]);
        print(nums, n, subs,i+1);

        //remove last added element 
        subs.remove(subs.size() - 1);
        print(nums, n, subs, i + 1);


       
    }
}