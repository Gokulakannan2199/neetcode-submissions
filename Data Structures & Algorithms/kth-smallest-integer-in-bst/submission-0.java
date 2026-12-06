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
    private List<Integer> res;
    private void addNode(TreeNode node) {
        if(node == null) return;
        addNode(node.left);
        res.add(node.val);
        addNode(node.right);
            
    }

    public int kthSmallest(TreeNode root, int k) {
        res = new ArrayList<>();
        addNode(root);
        for(Integer i : res)
            System.out.print(i + " ");
        return res.get(k - 1);
    }
}
