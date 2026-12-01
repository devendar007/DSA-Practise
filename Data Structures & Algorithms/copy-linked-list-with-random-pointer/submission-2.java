class Solution {
    public Node copyRandomList(Node head) {
        //i will follow four steps here
        //create deepcopy 
        Node temp=head;
        Node head2=new Node(100);
        Node temp2=head2;
       while(temp!=null){
        Node node=new Node(temp.val);
        temp2.next=node;
        temp=temp.next;
        temp2=temp2.next;
       }
       //create alternative link
      head2=head2.next;
        temp=head;
        temp2=head2;
    while(temp!=null){
        Node nxt=temp.next;
        temp.next=temp2;
        Node nxt2=temp2.next;
        temp2.next=nxt;
        temp=nxt;
        temp2=nxt2;
    }
        //now will assign random pointer
       
        temp=head;
        temp2=head2;
        while(temp!=null){
            if(temp.random!=null)
            temp2.random=temp.random.next;
            temp=temp2.next;
            if(temp!=null)
            temp2=temp.next;
        }
        //remove the alternative link
        temp=head;
        temp2=head2;
        while(temp!=null){
            temp.next=temp2.next;
            temp=temp.next;
            if(temp!=null){
            temp2.next=temp.next;
            temp2=temp2.next;
        }}
 return head2;
    }
}
