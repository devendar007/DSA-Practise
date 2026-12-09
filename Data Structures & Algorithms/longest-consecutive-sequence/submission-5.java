class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> st=new HashSet<>();
        if(nums.length==0) return 0;
     
        int max=1;
        for(int it:nums) st.add(it);
        for(int i=0;i<nums.length;i++){
        
           int num=nums[i];
           
        if(!st.contains(num-1)){
                int count=1;
                num++;
                while(st.contains(num)){
                    count++;
                    num++;
                }
                    max=Math.max(max,count);
             
            }
        
        }
        return max;
    }
}
