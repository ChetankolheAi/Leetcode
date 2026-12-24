class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean[]recordZeroRows = new boolean[rows];
        boolean[]recordZeroCols = new boolean[cols];
        for(int i=0;i<rows;i++){
            for(int j = 0;j<cols;j++){
                if(matrix[i][j]==0){
                    recordZeroRows[i] = true;
                    recordZeroCols[j] = true;
                }
            }
        }
        for(int i=0;i<rows;i++){
            if(recordZeroRows[i]){
                for(int k=0;k<cols;k++){
                    matrix[i][k] = 0;
                }
            }
        }
        for(int j=0;j<cols;j++){
            if(recordZeroCols[j]){
                for(int k=0;k<rows;k++){
                    matrix[k][j] = 0;
                }
            }
        }
    }
}