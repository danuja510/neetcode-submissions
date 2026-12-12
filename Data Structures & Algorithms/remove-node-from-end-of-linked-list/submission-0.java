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
        ListNode prev = head;
        ListNode current = head;
        ListNode temp = head;
        int i = 0;
        int j = 0;
        while (temp.next != null) {
            if (j - i == n - 1) {
                i++;
                prev = current;
                current = current.next;
            }

            j++;
            temp = temp.next;
        }
        if (current == head)
            return head.next;
        if (current == temp) {
            prev.next = null;
            return head;
        }
        prev.next = current.next;
        return head;
    }
}
