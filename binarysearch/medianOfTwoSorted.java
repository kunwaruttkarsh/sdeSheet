package binarysearch;

public class medianOfTwoSorted {

    //brute solutions will be directly find n/2 th index using linear search
    
}
 class Solution {

    //in this solution make bucketof(n+)/2 take 
    // take x elements from smaller array and rest from arr2 
    //now chech four correspong border elements in cuts 
    //to find first cut use binary search
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int n = nums1.length;
        int m = nums2.length;
        
        //take high as n
        int low = 0, high = n;

        while (low <= high) {

            int cut1 = (low + high) / 2;
            int cut2 = (n + m + 1) / 2 - cut1;
            
            //correcting indexing 
            int left1  = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int left2  = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];

            int right1 = (cut1 == n) ? Integer.MAX_VALUE : nums1[cut1];
            int right2 = (cut2 == m) ? Integer.MAX_VALUE : nums2[cut2];

            if (left1 <= right2 && left2 <= right1) {
            //if valid cut found 
                if ((n + m) % 2 == 0) {
                    return (Math.max(left1, left2) + Math.min(right1, right2)) / 2.0;
                } else {
                    return Math.max(left1, left2);
                }

            } else if (left1 > right2) {
                high = cut1 - 1;
            } else {
                low = cut1 + 1;
            }
        }

        return 0.0;
    }
}