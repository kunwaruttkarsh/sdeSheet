import java.util.Arrays;
class solution {
    public static void main(String[] args) {
        
    }

    public int[] missingRolls(int[] rolls, int mean, int n) {
        int mSum = 0;
        for (int roll : rolls){
            mSum += roll;
        }

        //mean= (mSum+nSum)/(m+n)
        int m = rolls.length; 

        int nSum = (mean*(m+n))-mSum;
        
        //end cases sum not possible 
        if (nSum>6*n || nSum<n){
            return new int[0] ;
        }

        int [] nRolls = new int [n];
        Arrays.fill(nRolls,1);
        nSum -= n;
        if(nSum==0){
            return nRolls;
        }
        int i=0;
        while(nSum != 0){    //filling one by one from left to right 
            nRolls[i] += 1;
            nSum -= 1;
            i++;
            if(i==n){
                i=0;
            }
        }
        
       return nRolls;
    }
}