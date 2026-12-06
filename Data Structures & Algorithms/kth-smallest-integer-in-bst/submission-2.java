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
    private int count, res;

    private void addNode(TreeNode node) {
        if(node == null) return;
        addNode(node.left);
        if(count-- == 0) {
            res = node.val;
            return;
        } 
        addNode(node.right);
            
    }

    public int kthSmallest(TreeNode root, int k) {
        count = k - 1;
        addNode(root);
        
        return res;
    }
}
