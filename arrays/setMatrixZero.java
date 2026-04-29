class setZeroes {
    public void setZeroes(int[][] matrix) {

         
//    int m=matrix.length, n=matrix[0].length;
//         int rowsArray[]= new int[m];
//         int colsArray[]= new int[n];
        
//         Arrays.fill(rowsArray,1);
//         Arrays.fill(colsArray,1);
        
//         for(int i=0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 if(matrix[i][j]==0){
//                     rowsArray[i]=0;
//                     colsArray[j]=0;
//                 }
//             }
//         }
        
//         for(int i=0;i<m;i++){
//             for(int j=0;j<n;j++){
//                 if(rowsArray[i]==0 || colsArray[j]==0)
//                     matrix[i][j]=0;
//             }
//         }


 




// this solution is th most optimised one having 
 // o(n2)time complexity and o(1)space complexity
 // considering first row and first column as the marking arraya  
        
        
        int m=matrix.length, n=matrix[0].length;
        boolean isRow0=false, isCol0=false;
        
        //check for zeroes in first row
        for(int j=0;j<n;j++){
            if(matrix[0][j]==0)
                isRow0=true;
        }
        
        //check for zeroes in first column 
        for(int i=0;i<m;i++){
            if(matrix[i][0]==0)
                isCol0=true;
        }
        
        //traversing in remaining matrix check for zeroes and marking in first row and columns 
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(matrix[i][j]==0){
                    matrix[i][0]=0;
                    matrix[0][j]=0;
                }
            }
        }
        
        //traversing and putting zeroes 
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                if(matrix[0][j]==0 || matrix[i][0]==0)
                    matrix[i][j]=0;
            }
        }
        
        //if first row and first column has zeroes then putting them zeroes 
        if(isRow0){
            for(int j=0;j<n;j++)
                matrix[0][j]=0;
        }
        
        if(isCol0){
            for(int i=0;i<m;i++)
                matrix[i][0]=0;
        }
    }
   
    }
