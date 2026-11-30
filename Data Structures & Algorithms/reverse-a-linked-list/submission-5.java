class Solution {
    public ListNode reverseList(ListNode head) {
        //we wiill do it in 2 ways : 1-> basic iteration.  2->. recursion
        //1= iteration 
        // ListNode prev=null;
        // ListNode curr=head;
        // ListNode nxt=head;
        // while(curr!=null){
        //     nxt=curr.next;
        //     curr.next=prev;
        //     prev=curr;
        //     curr=nxt;
        // }
        // return prev;
// now we will try recursion for this ,although this iteration based is space optimized than recursion one, but still we will try with recursion for better  grip in recursion

    if(head==null||head.next==null) return head;
    ListNode newHead=reverseList(head.next);
    head.next.next=head;
    head.next=null;
    return newHead;
    }
}
