

import java.util.ArrayList;

public class mergeSort {
    public static void main(String[] args) {
     int[] nums = {3,67,1,6,9,4,1,0};
     print(nums);
     int n = nums.length-1;
     mS(nums,0,n);
     print(nums);
    }

    //dividing function 
    public static void mS(int[] nums,int low, int high){
    
    //stop statement     
    while (low>=high){
        return;
    }

        int mid = low + (high-low)/2;

        mS(nums,low,mid);
        mS(nums,mid+1,high);

        merge(nums,low,mid,high);
    

    }
    //merge function 
    public static void merge (int[] nums, int low , int mid, int high){
        ArrayList<Integer> temp = new ArrayList<>();
        int left = low;
        int right = mid+1;

        //comparing and sorting two divided array
        while(left<=mid && right<=high){
            if (nums[left]<=nums[right]){
                temp.add(nums[left]);
                left++;
            }else{
                temp.add(nums[right]);
                right++;
            }
        }
        //leftovers 
        while (left <= mid) {
            temp.add(nums[left]);
            left++;
        }

        while (right <= high) {
            temp.add(nums[right]);
            right++;
        }
        
        //copying back to original array 
        for(int i=0; i<temp.size(); i++){
            nums[low+i]=temp.get(i);
        }
        }
    
    public static void print(int[] nums) {
        for(int ele: nums){
            System.out.print(ele+" ");

        }
        System.out.println();
    } 

    
}
