class tuple{
    int x;
    int y;
    Double d;
    tuple(int x,int y,Double d){
        this.x=x;
        this.y=y;
        this.d=d;
    }
}

class Solution {
    public int[][] kClosest(int[][] points, int k) {
    PriorityQueue<tuple> pq=new PriorityQueue<>((a,b)->Double.compare(a.d,b.d));
    for(int point[]:points){
        int x1=point[0];
        int y1=point[1];
        Double dist=Math.sqrt(Math.pow(x1,2)+Math.pow(y1,2));
        pq.add(new tuple(x1,y1,dist));
    }
    int ans[][]=new int[k][2];
    int i=0;

    while(k>0){
     tuple t=pq.poll();
     int x1=t.x;
     int y1=t.y;
   
     ans[i][0]=x1;
     ans[i][1]=y1;
     k--;
     i++;
    }
    return ans;

    }
}
