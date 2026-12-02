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
    public int maxDepth(TreeNode root) {
        Stack<Pair<TreeNode, Integer>> dfs = new Stack<>();
        int maxDep = 0;
        dfs.push(new Pair<>(root, 1));

        while(!dfs.isEmpty()) {
            Pair<TreeNode, Integer> curr = dfs.pop();
            TreeNode node = curr.getKey();
            int depth = curr.getValue();
            if(node != null) {
                maxDep = Math.max(maxDep, depth);
                dfs.push(new Pair<>(node.left, depth + 1));
                dfs.push(new Pair<>(node.right, depth + 1));
            }
        }

        return maxDep;
    }
}
