class Solution {
    public int helper(int idx,int buy,int prices[]){
        if(idx==prices.length) return 0;
        if(buy==0){
            return Math.max(helper(idx+1,buy,prices),-prices[idx]+helper(idx+1,1,prices));
        }
        else{
            return Math.max(helper(idx+1,buy,prices),prices[idx]+helper(idx+1,0,prices));
        }
    }
    public int maxProfit(int[] prices) {
        //prices = [10,1,5,6,7,1]. 
        //using recursion here
        //0 means we will buy the stock
        // return helper(0,0,prices);

        //i overcomplicated the things ,we can only buy one time here, i missed that
        int min=prices[0];
        int max=0;
        for(int i=1;i<prices.length;i++){
            max=Math.max(max,prices[i]-min);
            min=Math.min(min,prices[i]);
        }
        return max;
    }
}
