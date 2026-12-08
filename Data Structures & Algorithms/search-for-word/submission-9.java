class Solution {
    int drow[]={-1,0,1,0};
    int dcol[]={0,1,0,-1};
    public boolean helper(int idx,int i, int j,boolean vis[][],char board[][],String word){
        if(idx==word.length()){
            return true;
        }
        if(vis[i][j]) return false;
        vis[i][j]=true;
        for(int k=0;k<4;k++){
            int nrow=drow[k]+i;
            int ncol=dcol[k]+j;
           char ch=word.charAt(idx);
            if(nrow>=0&&ncol>=0&&nrow<board.length&&ncol<board[0].length&&(!vis[nrow][ncol])&&board[nrow][ncol]==ch){
       if(helper(idx+1,nrow,ncol,vis,board,word)) return true;
            }
        }
        vis[i][j]=false;
        return false;

    }
    public boolean exist(char[][] board, String word) {
        int n =board.length;
        int m=board[0].length;
        boolean isVis[][]=new boolean[n][m];
       for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            char ch=word.charAt(0);
            if(board[i][j]==ch&&helper(1,i,j,isVis,board,word)){
                return true;
            
            }
        }
       }
       return false;
    }
}
