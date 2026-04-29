package sdeSheet.graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class wordLadder2 {
    
}
class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Queue<ArrayList<String>> q = new LinkedList<>();
        ArrayList<String> ls = new ArrayList<>();
        ls.add(beginWord);
        q.add(ls);

        HashSet<String> set = new HashSet<>();
        for(int i = 0; i < wordList.size(); i++){
            set.add(wordList.get(i));
        }

        if(!set.contains(endWord)) return new ArrayList<>();

        List<List<String>> ans = new ArrayList<>();

        int level = 0;

        ArrayList<String> usedOnLevel = new ArrayList<>();
        usedOnLevel.add(beginWord);

        

        while(!q.isEmpty()){
            ArrayList<String> vec = q.poll();
        
            if(vec.size() > level){
               
                level++;
                for(String it : usedOnLevel){
                     set.remove(it);
                }
                usedOnLevel.clear();
            }

            String word = vec.get(vec.size()-1);
            if(word.equals(endWord)){
              
                if(ans.size() == 0){
                    ans.add(vec);
                }else if(ans.get(0).size() == vec.size()){
                    ans.add(vec);
                }
            }

            for(int i = 0; i < word.length(); i++){
                for(char c = 'a'; c <= 'z'; c++){
                    char[] wordArray = word.toCharArray();
                    wordArray[i] = c;
                    String nword = new String(wordArray);
                    if(set.contains(nword)){
                        vec.add(nword);
                        ArrayList <String> t = new ArrayList<>(vec);
                        q.add(t);
                        usedOnLevel.add(nword);
                        vec.remove(vec.size()-1);
                    }
                }
            }
            
        }

     return ans;

    }
}