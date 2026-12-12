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
    public ListNode removeNthFromEnd(ListNode head, int n) {
    //    ListNode p=head;
    //    int count=0;
    //    while(p!=null){
    //     p=p.next;
    //     count++;
    //    }
    //    if(n==count)
    //    return head.next;
    //    int c=count-n-1;
    //    ListNode temp=head;
    //    while(c-->0){
    //     temp=temp.next;
    //    }
    //   temp.next=temp.next.next;
    //   return head;

    ListNode dummy=new ListNode(0);
        ListNode slow=dummy;
        ListNode fast=dummy;
        dummy.next=head;
        for(int i=0;i<n;i++){
            fast=fast.next;
        }
        while(fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        return dummy.next;
    }
}
