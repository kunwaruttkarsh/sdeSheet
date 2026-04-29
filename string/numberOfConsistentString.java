import java.util.HashSet;
public class numberOfConsistentString {
    
}


class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        // Create a HashSet to store the allowed characters for quick lookup
        HashSet<Character> allow = new HashSet<>();
        for (int i = 0; i < allowed.length(); i++) {
            allow.add(allowed.charAt(i));
        }
        
        int count = 0; // Initialize the count of consistent strings
        // Iterate over each word in the words array
        for (int i = 0; i < words.length; i++) {
            boolean isConsistent = true; // Flag to check if the current word is consistent
            // Iterate over each character in the current word
            for (int j = 0; j < words[i].length(); j++) {
                if (!allow.contains(words[i].charAt(j))) {
                    isConsistent = false; // If a character is not in the allowed set, mark as inconsistent
                    break; // Exit the inner loop early
                }
            }
            if (isConsistent) {
                count++; // Increment count if the word is consistent
            }
        }
        return count; // Return the total count of consistent strings
    }
}
