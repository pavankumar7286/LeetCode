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
    public int length(ListNode head){
        int count = 0;
        ListNode curr = head;
        while(curr!=null){
            count++;
            curr = curr.next;
        }
        return count;
    }
    public ListNode deleteMiddle(ListNode head) {
        if(head == null || head.next == null){
            return null;
        }
        int size = length(head);
        int point = (size/2);
        ListNode ptr = head;
        
        while(point>0){
            if(point == 1){
                ptr.next = ptr.next.next;
                point--;
                break;
            }
            ptr = ptr.next;
            point--;
        }
        return head;
    }
}