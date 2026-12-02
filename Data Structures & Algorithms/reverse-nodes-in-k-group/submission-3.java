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
    public ListNode reverse(ListNode head){
        if(head==null||head.next==null) return head;
        ListNode newHead=reverse(head.next);
        head.next.next=head;
        head.next=null;
        return newHead;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        //lets dry run here itself
        //1-2-3-4-5-6.    we will traverse till k-1,  =t, next=t.next;    t.next=null;  temp=head initially. 3-2-1- null   4-5-6
        //. if(temp==head) head=t;      temp.next=nxt;
        // prevnode=temp;
        // 3-2-1-4-5-6
        //temp=temp.next;
        //if t==null return head;
        //t=6
        // reverse(temp);
        //6-5-4
        //prevnode.next=rev;
        
        ListNode prevNode=null;
        ListNode temp=head;
        while(temp!=null){
            ListNode t=temp;
            for(int i=1;i<k;i++){
                t=t.next;
                if(t==null) return head; 
            }
            ListNode nxt=t.next;
            t.next=null;
            ListNode rev=reverse(temp);
            if(prevNode!=null) prevNode.next=rev;
            if(temp==head) head=rev;
            temp.next=nxt;
            prevNode=temp;
            temp=temp.next;


        }
        return head;
    }
}
