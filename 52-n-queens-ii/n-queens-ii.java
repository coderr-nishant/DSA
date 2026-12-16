class Solution {
    public static boolean isValid(char[][] board,int col,int row, int n){
        //Left Upper diagonal
        int dupRow=row;
        int dupCol=col;
        while(row>=0&&col>=0){
            if(board[row][col]=='Q') return false;
            row--;
            col--;
        }
        // Left side
        row=dupRow;
        col=dupCol;
        while(col>=0){
            if(board[row][col]=='Q') return false;
            col--;
        }
        //Left Lower Diagonal
        row=dupRow;
        col=dupCol;
        while(row<n&&col>=0){
            if(board[row][col]=='Q') return false;
            col--;
            row++;
        }
        return true;
    }
    public static void nQueen(int count[],int col,char[][] board,int n){
        if(col==n){
            count[0]++;
            return;
        }
        for(int row=0;row<n;row++){
            if(isValid(board,col,row,n)){
                board[row][col]='Q';
                nQueen(count,col+1,board,n);
                //BackTrack
                board[row][col]='.';
            }
        }
    }
    public int totalNQueens(int n) {
        int count[]={0};        // you cannot pass count as variable because it is a primitive data type 
        //Note: Java passes primitive variables by value && An array is an object, so all recursive calls can update the same array.
        char board[][]=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        nQueen(count,0,board,n);
        return count[0];
    }
}