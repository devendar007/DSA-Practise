/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverse(ListNode temp){
        if(temp==null||temp.next==null) return temp;
        ListNode head=reverse(temp.next);
        temp.next.next=temp;
        temp.next=null;
        return head;
    }
    public void reorderList(ListNode head) {
        int len=0;
        ListNode temp=head;
        while(temp!=null){
            len++;
            temp=temp.next;
        }
        int mid=len/2;
        temp=head;
       for(int i=mid;i>0;i--){
     temp=temp.next;
       }
       ListNode rev=reverse(temp.next);
       temp.next=null;
    
       ListNode temp1=head;
       ListNode temp2=rev;
      
       while(temp2!=null){
        ListNode nxt1=temp1.next;
        ListNode nxt2=temp2.next;
        temp1.next=temp2;
        temp2.next=nxt1;
        temp1=nxt1;
        temp2=nxt2;
       }

    
      

    }
}
