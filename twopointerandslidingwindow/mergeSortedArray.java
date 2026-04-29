package twopointerandslidingwindow;

public class mergeSortedArray {
    
}
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        //half part of merge sort 
        
     int[] temp  = new int [m+n] ;
     int i = 0 ;
     int j = 0;

     while (i<m && j<n){
        if (nums1[i]<=nums2[j]){
            temp[i+j]=nums1[i];
            i++;
         }else{
            temp[i+j]=nums2[j];
            j++;

         }
     }
         while(i<m){
            temp[i+j]=nums1[i];
            i++;
         }
         while(j<n){
             temp[i+j]=nums2[j];
            j++;
         }

         for (int k=0 ; k<m+n; k++){
            nums1[k]=temp[k];
         }
     }

        
}