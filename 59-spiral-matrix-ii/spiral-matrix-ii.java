class Solution {
    public int[][] generateMatrix(int n) {
        int top=0,bottom=n-1;
        int left=0,right=n-1;
        int count=1;
        int mat[][]=new int[n][n];
        while(left<=right&&top<=bottom){
            for(int i=left;i<=right;i++){
                mat[top][i]=count;
                count++;
            }
            top++;
            for(int i=top;i<=bottom;i++){
                mat[i][right]=count;
                count++;
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    mat[bottom][i]=count;
                    count++;
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    mat[i][left]=count;
                    count++;
                }
                left++;
            }
        }
        return mat;
    }
}