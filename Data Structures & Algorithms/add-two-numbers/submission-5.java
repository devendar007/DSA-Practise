
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
       ListNode head=new ListNode(100);
       ListNode temp=head;
       int carry=0;
       while(l1!=null||l2!=null){
        int num1=0;
        int num2=0;
        if(l1!=null) num1+=l1.val;
        if(l2!=null) num2+=l2.val;
        int sum=num1+num2+carry;
        if(sum>9){
        carry=1;
        } else carry=0;
        int num=sum%10;
        ListNode node=new ListNode(num);
        temp.next=node;
        temp=temp.next;
       if(l1!=null) l1=l1.next;
       if(l2!=null) l2=l2.next;
       }  
       if(carry==1){
        ListNode node=new ListNode(1);
        temp.next=node;
       }
       return head.next;
    }
}
