class Solution {
    public void helper(int idx,int x,int nums[],int target,List<List<Integer>> ans,List<Integer> ds){
        if(idx==nums.length){
            if(x==target){
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        //picking the number
        if(nums[idx]+x<=target){
        ds.add(nums[idx]);
        helper(idx,x+nums[idx],nums,target,ans,ds);
        ds.remove(ds.size()-1);
        }
        //not pick
        
        helper(idx+1,x,nums,target,ans,ds);
        
    }
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        //as the numbers in nums are distinct, so don't need to worry about duplicacy we cant use pick and notpick method, it will work fine here
        List<List<Integer>> ans=new ArrayList<>();
        helper(0,0,nums,target,ans,new ArrayList<>());
        return ans;
    }
}
