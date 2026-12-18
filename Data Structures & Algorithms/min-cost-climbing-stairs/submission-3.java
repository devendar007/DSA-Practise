class Solution {
    public int helper(int idx,int cost[],int dp[]){
        if(idx>=cost.length) return 0;
        if(dp[idx]!=-1) return dp[idx];
        int stepOne=cost[idx]+helper(idx+1,cost,dp);
        int stepTwo=cost[idx]+helper(idx+2,cost,dp);
        return dp[idx]=Math.min(stepOne,stepTwo);
    }
    public int minCostClimbingStairs(int[] cost) {
        int dp[]=new int[cost.length];
        Arrays.fill(dp,-1);
        return Math.min(helper(0,cost,dp),helper(1,cost,dp));
    }
}
