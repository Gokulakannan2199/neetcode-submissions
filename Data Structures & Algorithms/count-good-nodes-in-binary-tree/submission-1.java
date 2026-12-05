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
    private int count = 0;
   

    private int maxNode(TreeNode node, int max) {
        if(node == null) return 0;

        count = node.val >= max ? 1 : 0;
        max = Math.max(node.val, max);

        count += maxNode(node.left, max); 
        count += maxNode(node.right, max);

        return count;
    }

    public int goodNodes(TreeNode root) {
        return maxNode(root, Integer.MIN_VALUE);
    }
}
