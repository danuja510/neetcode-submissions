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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode returnNode = null;
        int i = 0;
        ListNode prevNode = null;
        ListNode nextNode = null;
        ListNode checkpoint = null;
        ListNode lastCheckpoint = null;
        while (head != null) {
            if (prevNode == null)
                checkpoint = head;
            i++;
            if (i == k) {
                i = 0;
                nextNode = head.next;
                head.next = prevNode;
                if (nextNode != null) {
                    checkpoint.next = nextNode;
                }
                if (lastCheckpoint != null) {
                    lastCheckpoint.next = head;
                } else {
                    returnNode = head;
                }
                prevNode = null;
                lastCheckpoint = checkpoint;
                // swap
            } else {
                if (prevNode == null) {
                    nextNode = head.next;
                    head.next = null;
                    checkpoint = head;
                    prevNode = head;
                } else {
                    nextNode = head.next;
                    head.next = prevNode;
                    prevNode = head;
                }
            }
            head = nextNode;
        }
        if (i != 0) {
            ListNode temp = null;
            while (prevNode != null) {
                nextNode = prevNode.next;
                prevNode.next = temp;
                temp = prevNode;
                prevNode = nextNode;
            }
            lastCheckpoint.next = temp;
        }
        return returnNode;
    }
}
