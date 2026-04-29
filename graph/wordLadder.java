package sdeSheet.graph;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class wordLadder {
    
}

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        HashSet<String> set = new HashSet<>(wordList);

        if(!set.contains(endWord)) return 0;

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(beginWord,1));

        while(!q.isEmpty()){

            Pair p = q.poll();
            String word = p.first;
            int length = p.second;

            for(int i = 0; i < word.length(); i++){

                char arr[] = word.toCharArray();

                for(int j = 0; j < 26; j++){

                    arr[i] = (char)('a' + j);
                    String newWord = new String(arr);

                    if(newWord.equals(endWord)){
                        return length+1;
                    }

                    if(set.contains(newWord)){
                        set.remove(newWord);
                        q.add(new Pair(newWord,length+1));
                    }
                }
            }
        }
        return 0;
    }
}

class Pair{
    String first;
    int second;

    Pair(String first,int second){
        this.first = first;
        this.second = second;
    }
}

