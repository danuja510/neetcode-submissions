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
    public void reorderList(ListNode head) {
        Stack<ListNode> stack = new Stack();
        ListNode temp = head;
        while(temp!= null){
            stack.push(temp);
            temp = temp.next;
        }
        ListNode tail = stack.pop();
        
        tail.next = null;
        temp = head.next;
        while(head.next != tail && head != tail){
            head.next = tail;
            tail.next = temp;
            head=temp;
            temp = temp.next;
            tail = stack.pop();
            tail.next = null;
        }
    }
}
