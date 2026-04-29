package twopointerandslidingwindow;

public class backspaceCompare {
    
}
// class Solution {
//     public boolean backspaceCompare(String s, String t) {
//         return process(s).equals(process(t));
//     }
//     public String process(String s){
//         StringBuilder sb = new StringBuilder();
//         for(char c : s.toCharArray()){
//             if(c == '#'){
//                 if(sb.length() > 0){
//                     sb.deleteCharAt(sb.length() - 1);
//                 }
//             }else{
//                 sb.append(c);
//             }
//         }
//         return sb.toString();
//     }
// }

class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length()-1;
        int j = t.length()-1;
        int skipS = 0;
        int skipT = 0;

        while( i >= 0 || j >= 0){
            while(i >= 0){
                if(s.charAt(i) == '#'){
                    skipS++;
                    i--;
                }else if(skipS > 0){
                    skipS--;
                    i--;
                }else{
                    break;
                }
            }

            while(i >= 0){
                if(t.charAt(j) == '#'){
                    skipT++;
                    j--;
                }else if(skipT > 0){
                    skipT--;
                    j--;
                }else{
                    break;
                }
            }

            if(i>=0 && j>=0){
                if(s.charAt(i) != t.charAt(j)) return false;
            }else if(i>=0 || j>=0){
                 return false;
            }

            i--;
            j--;
        }

        return true;

    }
}