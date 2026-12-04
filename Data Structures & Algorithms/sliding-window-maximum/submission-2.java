class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        //let's solve this
        //brute force is n*k
        int ans[]=new int[nums.length-k+1];
        Deque<Integer> dq=new ArrayDeque<>();
        //with the help of deque we can reduce tc to o(n)
        int j=0;
        for(int i=0;i<nums.length;i++){
            while(dq.size()>0&&dq.peekFirst()<=(i-k)){
                dq.pollFirst();
            }
            while(dq.size()>0&&nums[dq.peekLast()]<=nums[i])
            dq.pollLast();
            dq.offerLast(i);
            if(i>=k-1){
                ans[j++]=nums[dq.peekFirst()];
            }
           
        }
        return ans;
    }
}
