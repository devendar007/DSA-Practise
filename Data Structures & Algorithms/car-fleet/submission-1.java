class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int car[][]=new int[position.length][2];
        for(int i=0;i<speed.length;i++){
            car[i][0]=position[i];
            car[i][1]=speed[i];
        }
      
        Arrays.sort(car,(a,b)->Integer.compare(b[0],a[0]));
        Stack<Double> st=new Stack<>();
        for(int i=0;i<speed.length;i++){
         double time=(double)((target-car[i][0])*1.0)/(car[i][1]*1.0);
         if(st.size()==0||st.peek()<time){
            st.add(time);
         }
         //else it will be joining the same fleet as the time of this car is less than the car infront of us,
    
        }
  return st.size();
    }
}
