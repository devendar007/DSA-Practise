
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
ListNode slow=head;
ListNode fast=head;
if(head.next==null) return null;
for(int i=0;i<n;i++){
    slow=slow.next;
}
if(slow==null) return fast.next;
while(slow.next!=null){
    slow=slow.next;
    fast=fast.next;
}

fast.next=fast.next.next;
    return head;
    }
}
