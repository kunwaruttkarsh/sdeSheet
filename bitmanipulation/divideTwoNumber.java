package bitmanipulation;

public class divideTwoNumber {
    
}
class Solution {
    public int divide(int dividend, int divisor) {
        if(dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
       
        int quo = 0;
        int sign = 1;

        if((divisor < 0) ^ (dividend < 0)){
          sign = -1;
        }

        long dvs = Math.abs((long)divisor);
        long dvd = Math.abs((long)dividend);

         while(dvd >= dvs){
            int shift = 0;

            while(dvd >= (dvs << shift)){
                shift++;
            }

            shift--;

            quo += 1 << shift;
            dvd -= dvs << shift;
        }
        
        return sign * quo;
    }
}