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
    public ListNode mergeNodes(ListNode head) {
        ListNode ptr = head.next;
        ListNode ans = head;
        
        int value = 0;
        while(ptr != null){
            if(ptr.val!=0){
                value += ptr.val;
        
            }else{
                ans.val = value;
                ans.next = ptr.next;
                ans = ans.next;
                value = 0;
            }
            ptr = ptr.next;
        }

        return head;
    }
}