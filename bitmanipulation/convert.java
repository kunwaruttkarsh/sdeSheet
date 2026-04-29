package bitmanipulation;

public class convert {
    public static void main(String[] args) {
        int num = 16;
        String binaryNum = "1010";

        System.out.println(toDecimal(binaryNum));
        System.out.println(toBinary(num));
    }
    
    public static int toDecimal(String binaryNum){
        int num = 0;
        int power = 1;
       for(int i = binaryNum.length()-1; i >= 0; i--){
           num += (binaryNum.charAt(i) - '0')*power;
           power *= 2;
       }
       return num;
    }

    public static String toBinary(int num){
        if(num == 0 ) return "0";
        StringBuilder binary = new StringBuilder();
        while(num > 0){
            binary.append(num%2);
            num /= 2;
        }

        return binary.reverse().toString();
    }
}
