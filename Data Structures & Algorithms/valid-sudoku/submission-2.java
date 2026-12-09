class Solution {
    public boolean valid(int r,int c,char ch,char board[][]){
        int n=board.length;
        int m=board[0].length;
        //checking vertically
        for(int i=0;i<n;i++){
            if(i==r) continue;
            if(board[i][c]==ch) return false;
        }
        //checking horizontally
        for(int j=0;j<m;j++){
            if(j==c) continue;
            if(board[r][j]==ch) return false;
        }
        //checking 3*3
        int srow=(r/3)*3;
        int scol=(c/3)*3;
        for(int i=srow;i<srow+3;i++){
            for(int j=scol;j<scol+3;j++){
                if(i==r&&j==c) continue;
                if(board[i][j]==ch) return false;
            }
        }
        return true;
    }
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]!='.'){
                    char ch=board[i][j];
                    if(!valid(i,j,ch,board)) return false;
                }
            }
        }
        return true;
    }
}
