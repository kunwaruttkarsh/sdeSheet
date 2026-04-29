package stackandqueue;

public class basicCalculator2 {
    
}
class Solution {
    public int calculate(String s) {
        Stack<Integer> st = new Stack<>();
        int number = 0;
        char operator = '+';

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                number = number*10 + (c - '0');
            }

            if((!Character.isDigit(c) && c != ' ') || i == s.length()-1){

                if(operator == '+'){
                    st.push(number);
                }else if(operator == '-'){
                    st.push(-1*number);
                }else if(operator == '*'){
                    st.push(st.pop() * number);
                }else if(operator == '/'){
                    st.push(st.pop() / number);
                }

                number = 0;
                operator = c;
            }
        }

        int sum = 0;
        while(!st.isEmpty()){
            sum += st.pop();
        }

        return sum;
    }
}