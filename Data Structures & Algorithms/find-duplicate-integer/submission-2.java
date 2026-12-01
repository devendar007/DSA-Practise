class Solution {
    public int findDuplicate(int[] nums) {
   // we need to solve it without using any extra space
   // we can use hare and tortoise algorithm here
   //the reason of using hare and tortoise algo is it is given that nums will lie under [1,n]. that means we can treat nums as index here
    int slow=nums[0];
    int fast=nums[0];
    while(true){
        slow=nums[slow];
        fast=nums[nums[fast]];
        if(slow==fast) break;
    }
  slow=nums[0];
  while(slow!=fast){
    slow=nums[slow];
    fast=nums[fast];
  }
  return slow;
    }
}
