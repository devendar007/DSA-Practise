class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int i=0;
        int n=nums.length;
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
        while(i<n){
            while(i>0&&i<n&&nums[i]==nums[i-1]) {
                i++;
                continue;
            }
       int j=i+1;
       int k=n-1;
       while(j<k){
       int sum=nums[i]+nums[j]+nums[k];
       if(sum<0){
        j++;
       }
       else if(sum>0) {
        k--;
       }
       else{
        List<Integer> temp=Arrays.asList(nums[i],nums[j],nums[k]);
        ans.add(temp);
        j++;
        k--;
        while(j<k&&nums[j]==nums[j-1]) j++;
        while(j<k&&nums[k]==nums[k+1]) k--;
       }
       }
       i++;
        }
        return ans;
    }
}
