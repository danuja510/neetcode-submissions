/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> nodeMap = new HashMap();
        nodeMap.put(null, null);
        if (head == null)
            return null;
        Node returnNode = new Node(head.val);
        Node temp = returnNode;
        nodeMap.put(head, temp);
        while (head != null) {
            if (nodeMap.containsKey(head.next)) {
                temp.next = nodeMap.get(head.next);
            } else {
                Node next = new Node(head.next.val);
                temp.next = next;
                nodeMap.put(head.next, next);
            }
            if (nodeMap.containsKey(head.random)) {
                temp.random = nodeMap.get(head.random);
            } else {
                Node random = new Node(head.random.val);
                temp.random = random;
                nodeMap.put(head.random, random);
            }
            head = head.next;
            temp = temp.next;
        }
        return returnNode;
    }
}
