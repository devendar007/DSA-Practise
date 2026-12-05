class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
          int n1=nums1.length;
                                                                                                                                                int n2=nums2.length;
                                                                                                                                                if(n1>n2) return   findMedianSortedArrays(nums2,nums1);
int st=0;
int end=n1;
int mid=(n1+n2)/2;
while(st<=end){
int first=st+(end-st)/2;
int rem=mid-first;
int px1=first==0?-(int)1e9:nums1[first-1];
int px2=first==n1?(int)1e9:nums1[first];
int py1=rem==0?-(int)1e9:nums2[rem-1];
int py2=rem==n2?(int)1e9:nums2[rem];
if(px1<=py2&&px2>=py1){
    if((n1+n2)%2==0){

        return (Math.max(px1,py1)*1.0+Math.min(px2,py2)*1.0)/2.0;
    }
    else return Math.min(px2,py2)*1.0;
}else if(px1>py2){                   //due to naming confusion i made wrong shift here
    end=first-1;
}else st=first+1;

}
return 1.0;
    }
}
