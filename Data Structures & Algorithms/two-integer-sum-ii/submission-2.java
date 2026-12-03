class Solution {
    public int[] twoSum(int[] numbers, int target) {
        //as it is sorted so two pointer will be more beneficial here
        int i=0;
        int j=numbers.length-1;
        while(i<j){
            int sum=numbers[i]+numbers[j];
            if(sum==target){
                return new int[]{i+1,j+1};
            }
            else if(sum<target){
                i++;
            }
            else j--;
        }
        return new int[]{-1,-1};
    }
}
