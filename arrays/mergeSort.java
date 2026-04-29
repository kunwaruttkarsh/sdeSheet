public class mergeSort {
    
}
class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length-1);
        return nums;
    }

    public void mergeSort(int[] nums, int low, int high){

        if(low >= high) return;

        int mid = ((high-low)/2)+low;

        mergeSort(nums, low, mid);
        mergeSort(nums, mid+1, high);

        merge(nums, low, mid, high);

    }

    public void merge(int[] nums, int low, int mid, int high){

        int n1 = mid - low +1;
        int n2 = high - mid;

        int[] temp1 = new int[n1];
        int[] temp2 = new int[n2];

        for(int i = 0; i < n1; i++) temp1[i] = nums[low + i];
        for(int i = 0; i < n2; i++) temp2[i] = nums[mid + 1 + i];

        int i = 0, j = 0, k = low;

        while(i < n1 && j < n2){
            if(temp1[i] <= temp2[j]){
                nums[k++] = temp1[i++];
            }else{
                nums[k++] = temp2[j++];
            }
        }

        while(i < n1) nums[k++] = temp1[i++];
        while(j < n2) nums[k++] = temp2[j++];

        


    }
}

