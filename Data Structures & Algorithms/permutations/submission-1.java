class Solution {
    public void swap(int i,int j,int nums[]){
        // nums[i]=nums[i]+nums[j];
        // nums[j]=nums[i]-nums[j];
        // nums[i]=nums[i]-nums[j];
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
    
    public void helper(int idx,int nums[],List<List<Integer>> ans){
        if(idx==nums.length){
            List<Integer> ds=new ArrayList<>();
            for(int it:nums) ds.add(it);
            ans.add(ds);
            return;
        }
        for(int i=idx;i<nums.length;i++){
            swap(i,idx,nums);
            helper(idx+1,nums,ans);
            swap(i,idx,nums);
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        helper(0,nums,ans);
    return ans;
    }
}
