class Solution {
    public void helper(int idx,int x,int target,int nums[],List<List<Integer>> ans,List<Integer> ds ){
       
            if(x==target){
                ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=idx;i<nums.length;i++){
            if(i!=idx&&nums[i]==nums[i-1]) continue;
            if((nums[i]+x)<=target){
                ds.add(nums[i]);
                helper(i+1,x+nums[i],target,nums,ans,ds);
                ds.remove(ds.size()-1);
            }
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        //so this question is extension of previous question as we discussed there were no duplicates elements in the previous question,  so now we need to handle the duplicasy case also
        //the brute force could be :  we can use set here to avoid duplicasy
        //but we need to optimize the space, need to think of better approach
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(candidates);
        //we are sorting the array so that it will become easier to detect duplicates 
        helper(0,0,target,candidates,ans,new ArrayList<>());
        return ans;
    }
}
