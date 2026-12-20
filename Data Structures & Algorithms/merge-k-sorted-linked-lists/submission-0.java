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
    public ListNode mergeKLists(ListNode[] lists) {
        boolean iterate = true;
        ListNode returnList = null;
        ListNode prevNode = null;
        if (lists.length == 0)
            return null;
        while (iterate) {
            iterate = false;
            Integer minNodeIndex = null;
            for (int i = 0; i < lists.length; i++) {
                if (lists[i] != null) {
                    iterate = true;
                    if (minNodeIndex == null || lists[minNodeIndex].val > lists[i].val) {
                        minNodeIndex = i;
                    }
                }
            }

            if (iterate) {
                ListNode tempNode = new ListNode(lists[minNodeIndex].val);
                if (prevNode != null) {
                    prevNode.next = tempNode;
                }
                prevNode = tempNode;
                if (returnList == null) {
                    returnList = tempNode;
                }
                lists[minNodeIndex] = lists[minNodeIndex].next;
            }
        }
        return returnList;
    }
}
