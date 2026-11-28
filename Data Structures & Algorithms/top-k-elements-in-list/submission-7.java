class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        //our solution is not optimized for negative scenario , need to optimized this
       //the size of the array   will lie           1 <= nums.length <= 10^4
       //our solution is now optimized for negative case,  but now we need to handle same frequency case , let's handle that
       //to handle that array of integer will not be suffecient,, it will be array of list
    List<Integer> arr[]=new ArrayList[nums.length+1];
    //i will consider the count of each elements as index of my arr ,
    HashMap<Integer,Integer> mp=new HashMap<>();
    for(int i=0;i<nums.length;i++){
        mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
    }
    System.out.println(mp.get(-1));

    //i think i am missing the case of same frequency ,  //. will handle it later
   for(Map.Entry<Integer,Integer> entry:mp.entrySet()){
    // arr[entry.getValue()]=entry.getKey();
    // System.out.println(entry.getKey());
    if(arr[entry.getValue()]==null) arr[entry.getValue()]=new ArrayList<>();
    arr[entry.getValue()].add(entry.getKey());
   }
   int ans[]=new int[k];
   int j=0;
   //logging the freq
  
   
   for(int i=arr.length-1;i>=0&&k>0;i--){
   
    //  ans[j++]=arr[i];
    List<Integer> temp=arr[i];
    if(temp!=null){
   for(int it:temp){
    ans[j++]=it;
     k--;
   }}}
   return ans;
    }
}
