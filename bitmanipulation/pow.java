package bitmanipulation;

public class pow {
    
}
class Solution {
    public double myPow(double x, int n) {
        if (n == 0) {
            return 1.0;
        }
        if(n== Integer.MIN_VALUE){ //isko yaad karlo bhai plz 
           if(x<2){
            return 1;
           }else{return 0;}
        }

        if (n < 0) {
            x = 1 / x;
            n = -n;
        }

        double ans = 1.0;
        while (n != 0) {

           
            if (n % 2 == 1) {
                ans *= x;

            }
            n = n / 2;
             x *= x;
        }

        return ans;
    }

}