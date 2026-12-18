class Solution {
    public int helper(int step,int n,int dp[]){
        if(step>n) return 0;
        if(step==n) return 1;
        if(dp[step]!=-1) return dp[step];
        int oneStep=helper(step+1,n,dp);
        int twoStep=helper(step+2,n,dp);
        return dp[step]=oneStep+twoStep;
    }
    public int climbStairs(int n) {
        // int dp[]=new int[n];
        // Arrays.fill(dp,-1);
        //  helper(0,n,dp);
        //  return dp[0];
        int dp[]=new int[n+1];
        dp[n]=1;
       for(int i=n-1;i>=0;i--){
        int l=0;
        int r=0;
        if(i+1<=n) l=dp[i+1];
        if(i+2<=n) r=dp[i+2];
        dp[i]=l+r;
       }
        return dp[0];
    }
}
