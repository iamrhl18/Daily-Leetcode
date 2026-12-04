/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        if(head==null || head.next==null) return null;
        ListNode slow = head;
        ListNode fast = head;

        // Detect the cycle in this first if not return null
        do{
            if(slow==null) return null;
            slow = slow.next;
            if(fast == null || fast.next == null) return null;
            fast = fast.next.next;
        }while(slow != fast);

        ListNode temp = head;
        while(temp != slow){
            slow = slow.next;
            temp = temp.next;

        }
        return temp;

    }
}