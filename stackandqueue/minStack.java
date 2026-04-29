package stackandqueue;

import java.util.ArrayList;

public class minStack {
    
}
class MinStack {

    ArrayList<Long> st;
    long min;
    long top;

    public MinStack() {
        st = new ArrayList<>();
        min = Long.MAX_VALUE;
        top = -1;
    }
    
    public void push(int val) {
        long v = val;

        if(v < min){
            long newVal = 2*v - min;
            st.add(newVal);
            min = v;
        }else{
            st.add(v);
        }

        top++;
    }
    
    public void pop() {
        if(top >= 0){

            long val = st.get((int)top);

            if(val < min){
                min = 2*min - val;
            }

            st.remove(st.size()-1);
            top--;
        }
    }
    
    public int top() {

        if(top < 0) return -1;

        long val = st.get((int)top);

        if(val < min){
            return (int)min;
        }

        return (int)val;
    }
    
    public int getMin() {
        return (int)min;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */