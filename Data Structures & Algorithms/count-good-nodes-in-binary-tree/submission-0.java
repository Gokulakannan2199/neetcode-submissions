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

        if(max <= node.val) {
            count++;
            System.out.println(node.val);
            max = node.val;
        }

        int left = maxNode(node.left, max); 
        int right = maxNode(node.right, max);

        return Math.max(left, right);
    }

    public int goodNodes(TreeNode root) {
        maxNode(root, Integer.MIN_VALUE);
        return count;
    }
}
