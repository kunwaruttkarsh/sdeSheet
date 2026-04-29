import java.util.HashMap;

class Solution {

    public String minWindow(String s, String t) {
        HashMap <Character,Integer> freq = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            freq.put(t.charAt(i), freq.getOrDefault(t.charAt(i), 0) + 1);
        }
        int l = 0, r = 0, minLen = Integer.MAX_VALUE;
        int count = freq.size();
        String ans = "";

        while (r < s.length()) {
            char c = s.charAt(r);
            if (freq.containsKey(c)) {
                freq.put(c, freq.get(c) - 1);

                if (freq.get(c) == 0) {
                    count--;
                }
            }
            while (count == 0) {
                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    ans = s.substring(l, r + 1);
                }
                char d = s.charAt(l);


                if (freq.containsKey(d)) {
                    freq.put(d, freq.get(d) + 1);
                    if (freq.get(d) > 0) {
                        count++;
                    }
                }
                l++;
            }
            r++;
        }
        return ans;
        
    }
}