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
        int dp[]=new int[n];
        Arrays.fill(dp,-1);
         helper(0,n,dp);
         return dp[0];
    }
}
