class Solution {
    public int calculateHour(int piles[],int k){
     int count=0;
     for(int i=0;i<piles.length;i++){
        count+=Math.ceil((piles[i]*1.0)/(k*1.0));
     }
     return count;
    }
    public int minEatingSpeed(int[] piles, int h) {
     //so here piles means stack of bananas
     //so basically , we have been given piles of banana and the hour , we just have to determine minimum possible value of k, so that monkey can eat all piles within h hour,
     int st=1;
     int end=-(int)1e9;
     for(int i=0;i<piles.length;i++){
        end=Math.max(end,piles[i]);
     }   
     int ans=end;
     while(st<=end){
        int mid=st+(end-st)/2;
        int hour=calculateHour(piles,mid);
        if(hour<=h){
            System.out.println(mid);
            ans=mid;
            end=mid-1;
        }
        else{
            st=mid+1;
        }
     }
     return ans;
    }
}
