/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null)
            return 0;
        Max max = new Max();
        max.val = 0;
        getDepth(root, max);
        return max.val;
    }

    private int getDepth(TreeNode root, Max max) {
        if (root == null)
            return 0;
        
        int left = getDepth(root.left, max);
        int right = getDepth(root.right, max);
        if (left > max.val)
            max.val = left;
        if (right > max.val)
            max.val = right;
        if ((left + right) > max.val)
            max.val = (left + right);
        System.out.println(root.val+ ", " + left+ ", " + right+ ", " + max.val);
        if (left > right)
            return left +1;
        else
            return right +1;
    }

    class Max {
        int val;
    }
}
