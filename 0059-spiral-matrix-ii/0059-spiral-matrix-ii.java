class Solution {
    public int[][] generateMatrix(int n) {
        int[][] arr = new int[n][n];

        int count = 1;

        int minRow = 0;
        int maxRow = n-1;
        int minCol = 0;
        int maxCol = n-1;

        while(count<=n*n){
            //minRow is fixed
            for(int i = minCol ; i <= maxCol ; i++){
                arr[minRow][i]=count;
                count++;
            }
            //maxCol is fixed
            for(int i = minRow+1 ; i <= maxRow ; i++){
                arr[i][maxCol]=count;
                count++;
            }
            //maxRow is fixed
            for(int i = maxCol-1 ; i >= minCol ; i--){
                arr[maxRow][i]=count;
                count++;
            }
            //minCol is fixed
            for(int i = maxRow-1 ; i >= minRow+1 ; i--){
                arr[i][minCol]=count;
                count++;
            }
            minCol++;
            maxCol--;
            minRow++;
            maxRow--;
        }
        return arr;
    }
}