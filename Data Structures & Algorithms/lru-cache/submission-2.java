
class Node{
    int key;
    int value;
    Node next;
    Node prev;
    Node(int key,int value){
        this.key=key;
        this.value=value;
        prev=next=null;
    }
}
class LRUCache {
     Node head;
     Node tail;
     int capacity;
     Map<Integer,Node> mp;
    public LRUCache(int capacity) {
        head=new Node(100,00);
        tail=new Node(10,0);
        this.capacity=capacity;
        head.next=tail;
        tail.prev=head;
        mp=new HashMap<>();
    }
    
    public int get(int key) {
    if(!mp.containsKey(key)) return -1;
    remove(mp.get(key));
    insert(mp.get(key));
    return mp.get(key).value;    
    }
   public void insert(Node node){
    tail.prev.next=node;
    node.prev=tail.prev;
    node.next=tail;
    tail.prev=node;
   }   
   public void remove(Node node){
    node.prev.next=node.next;
    node.next.prev=node.prev;

   } 

    public void put(int key, int value) {
        if(!mp.containsKey(key)){
            if(capacity==mp.size()) {
                Node node=head.next;
            remove(node);
            mp.remove(node.key);
            }
            Node node=new Node(key,value);
            mp.put(key,node);
            insert(node);
          
        }else{
       Node node=new Node(key,value);
            remove(mp.get(key));
             mp.put(key,node);
            insert(node);
        }
    }
}
