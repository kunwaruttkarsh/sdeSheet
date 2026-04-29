package binarysearch;

public class bookAllocation {
    
}
class Solution {
    public int findPages(int[] arr, int k) {
        int books = arr.length;
        if(k > books) return -1;
        
        
        int low = 0;
        int high = 0;
        for(int pages : arr){
            low = Math.max(low, pages);
            high += pages;
        }
        
        int pages = high;
        
        while(low <= high){
            
            int mid = (high+low)/2;
            
            if(canHold(arr, mid, k)){
                pages = Math.min(pages, mid);
                high = mid-1;
            }else{
                low = mid+1;
            }
            
        }
        
        return pages;
        
    
    }
    
    boolean canHold(int[] arr, int pages, int k){
        int students = 1;
        int pageStudent = 0;
        
        for(int page : arr){
            if(pageStudent + page <= pages){
                pageStudent += page;
            }else{
                students++;
                pageStudent = page;
            }
        }
        
        return (students <= k);
    }
}