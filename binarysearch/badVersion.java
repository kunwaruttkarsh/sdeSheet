package binarysearch;

public class badVersion {
    
}
/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 0;
        int r = n;
        int result = n;

        while(l <= r){
            int mid = ((r-l)/2) + l;
            
            if(isBadVersion(mid)){
                result = mid;
                r = mid-1;
            }else{
                l = mid+1;
            }
        }

        return result;
    }

}

class VersionControl{
    protected boolean isBadVersion(int mid) {
        throw new UnsupportedOperationException("Unimplemented method 'isBadVersion'");
    }
}