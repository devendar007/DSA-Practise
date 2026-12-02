
class Solution {
    public ListNode merge(ListNode n1,ListNode n2){
        ListNode head=new ListNode(1);
        ListNode temp=head;
        while(n1!=null&&n2!=null){
            if(n1.val>n2.val){
                temp.next=n2;
                n2=n2.next;
                temp=temp.next;
            }
            else{
                temp.next=n1;
                n1=n1.next;
                temp=temp.next;
            }
        }
        if(n1!=null) temp.next=n1;
        if(n2!=null ) temp.next=n2;
        return head.next;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0) return null;
     ListNode head=lists[0];
     for(int i=1;i<lists.length;i++){
        head=merge(head,lists[i]);
     }
     return head;
    }
}
