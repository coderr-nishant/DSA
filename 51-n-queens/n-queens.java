class Solution {
    public static boolean isSafe(int row,int col,char[][] board, int n){
        int dupRow=row;
        int dupCol=col;
        //upper diagonal
        while(row>=0&&col>=0){
            if(board[row][col]=='Q') return false;
            row--;
            col--;
        }
        //Left side
        row=dupRow;
        col=dupCol;
        while(row>=0&&col>=0){
            if(board[row][col]=='Q') return false;
            col--;
        }
        //Lower Diagonal
        row=dupRow;
        col=dupCol;
        while(row<n&&col>=0){
            if(board[row][col]=='Q') return false;
            row++;
            col--;
        }
        return true;
    }
    public static void queen(int n,int col,List<List<String>> ans,char[][] board){
        if(n==col){
            List<String> list=new ArrayList<>();
            for(int i=0;i<n;i++){
                list.add(new String(board[i]));
            }
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int row=0;row<n;row++){
            if(isSafe(row,col,board,n)){
                board[row][col]='Q';
                queen(n,col+1,ans,board);

                //backtrack
                board[row][col]='.';
            }
        }
        
    }
    public List<List<String>> solveNQueens(int n) {
        char board[][]=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        List<List<String>> ans=new ArrayList<>();
        queen(n,0,ans,board);
        return ans;
    }
}