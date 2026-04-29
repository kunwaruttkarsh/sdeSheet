import java.util.ArrayList;
import java.util.List;


   class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        if (numRows == 0){
             return triangle;
        }
        List<Integer> row0 = new ArrayList<>();
            row0.add(0,1);
            triangle.add(0,row0);

             List<Integer> rowPre = new ArrayList<>();
             rowPre.addAll(row0);

        for(int i=1; i<numRows; i++){
            List<Integer> row = new ArrayList<>();
           row.add(0,1);
           
           for (int j = 1; j<i ; j++){
               int value = rowPre.get(j-1)+rowPre.get(j);
               row.add(j,value);
               
            }
            row.add(i,1);
            triangle.add(i,row);
            rowPre.clear();
            rowPre.addAll(row); 

        }
        return triangle;
    }
}