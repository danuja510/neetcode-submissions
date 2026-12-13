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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int cf = 0;
        ListNode returnNode = new ListNode();
        ListNode temp = returnNode;
        while (l1 != null || l2 != null || cf > 0) {
            int add = (l1 != null ? l1.val : 0) + (l2 != null ? l2.val : 0) + cf;
            cf = 0;
            if (add > 9) {
                cf = add / 10;
                add = add % 10;
            }
            System.out.println(add + ", " + cf);
            temp.val = add;
            if (l1 != null)
                l1 = l1.next;
            if (l2 != null)
                l2 = l2.next;
            if (l1 != null || l2 != null || cf > 0) {
                temp.next = new ListNode();
                temp = temp.next;
            }
        }
        return returnNode;
    }
}
