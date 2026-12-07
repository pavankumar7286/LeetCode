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
        ListNode curr = head;
        ListNode pre = null;

        while(curr!=null){
            ListNode temp = curr.next;
            curr.next = pre;
            pre = curr;
            curr = temp;
        }
        return pre;

    }
    public ListNode doubleIt(ListNode head) {
        ListNode dummy = new ListNode(-1);
        ListNode ans = dummy;

        ListNode ptr = reverse(head);
        int carry = 0;
        while(ptr!=null){
            int value = ptr.val*2 + carry;
            int d = value%10;
            carry = value/10; 
            ListNode temp = new ListNode(d);
            dummy.next = temp;
            dummy = dummy.next;
            ptr = ptr.next;
        }
        if(carry > 0){
            ListNode temp = new ListNode(carry);
            dummy.next = temp;
            dummy = dummy.next;
        }

        return reverse(ans.next);
    }
}