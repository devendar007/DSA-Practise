class Solution {
    public boolean isPossible(int r,int c,char board[][]){
        //checking horizontally
for(int j=0;j<board.length;j++){
    if(board[r][j]=='Q') return false;
}
//checking vertically
for(int i=0;i<board.length;i++){
    if(board[i][c]=='Q') return false;

}
//checking upper left diagonal
int i=r;
int j=c;
while(i>=0&&j>=0){
    if(board[i][j]=='Q') return false;
    i--;
    j--;
}
//checking upper right diagonal
i=r;
j=c;
while(i>=0&&j<board.length){
      if(board[i][j]=='Q') return false;
      i--;
      j++;
}
//checking lower left diagonal
i=r;
j=c;
while(i<board.length&&j>=0){
      if(board[i][j]=='Q') return false;
      i++;
      j--;
}
//checking lower right diagonal
i=r;
j=c;
while(i<board.length&&j<board.length){
      if(board[i][j]=='Q') return false;
      i++;
      j++;
}
return true;
    }
    public void helper(int r,int c,char board[][],List<List<String>> ans,int n){
       if(r>=n){
        List<String> temp=new ArrayList<>();
        for(int i=0;i<n;i++){
            StringBuilder sb=new StringBuilder();
            for(int j=0;j<n;j++){
             sb.append(board[i][j]);
            }
            temp.add(sb.toString());
        }
        ans.add(new ArrayList<>(temp));
        return;
       }
       if(c>=n) return;
       
      if(isPossible(r,c,board)){
         board[r][c]='Q';
         helper(r+1,0,board,ans,n);
         board[r][c]='.';
      }
        helper(r,c+1,board,ans,n);
      


    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
      char board[][]=new char[n][n];
       for(int i=0;i<n;i++){
       for(int j=0;j<n;j++){
        board[i][j]='.';
       }
       }
     
        helper(0,0,board,ans,n);
       return ans;
    }
}
