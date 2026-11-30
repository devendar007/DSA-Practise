class Solution {
    public ListNode reverseList(ListNode head) {
        //we wiill do it in 2 ways : 1-> basic iteration.  2->. recursion
        //1= iteration 
        ListNode prev=null;
        ListNode curr=head;
        ListNode nxt=head;
        while(curr!=null){
            nxt=curr.next;
            curr.next=prev;
            prev=curr;
            curr=nxt;
        }
        return prev;
    }
}
