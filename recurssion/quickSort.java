

public class quickSort {
    public static void qS(int[] nums, int low, int high){
       if (low<high){
         
        
        int pI = partitionIndex(nums, low, high);

        qS(nums, low, pI-1);
        qS(nums, pI+1, high);
    }
    }
    public static int partitionIndex(int[] nums, int low, int high){

        int pivot = nums[low];
        int i = low;
        int j= high;

         while (i < j) {
            while (i < high && nums[i] <= pivot) {
                i++;
            }
            while (j>=low && nums[j] > pivot) {
                j--;
            }
            if (i < j) {
                swap(nums, i, j);
            }
        }
        swap(nums, low, j);
        return j;
    }
    public static void swap(int[] nums, int a, int b){
        int temp = nums[a];
        nums[a]= nums[b];
        nums[b]=temp;
    }
    public static void print(int[] nums) {
        for(int ele: nums){
            System.out.print(ele+" ");

        }
        System.out.println();
    } 

    public static void main(String[] args) {
        int[] nums = {3,67,1,6,9,4,1,0};
        print(nums);
        int n = nums.length-1;
        qS(nums,0,n);
        print(nums);
    }
   
}
