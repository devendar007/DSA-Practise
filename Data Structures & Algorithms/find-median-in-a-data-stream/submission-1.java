class MedianFinder {
PriorityQueue<Integer> max=new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<Integer> min=new PriorityQueue<>();
boolean odd=true;
    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        if(odd){
            min.add(num);
            max.add(min.poll());
        }else{
            max.add(num);
            min.add(max.poll());
        }
        odd=!odd;
    }
    
    public double findMedian() {
        if(!odd) return max.peek()*1.0;
        else {
            return ((max.peek()*1.0)+(min.peek()*1.0))/2.0;
        }
    }
}
