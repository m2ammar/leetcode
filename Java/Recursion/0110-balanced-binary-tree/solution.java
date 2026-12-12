/**
 * 110. Balanced Binary Tree
 * TreeNode is provided by LeetCode.
 */
class Solution {
    public boolean isBalanced(TreeNode root) {

        if (root == null) {
            return true;
        }

        int diff = height(root.left) - height(root.right);

        return diff <= 1 && diff >= -1
                && isBalanced(root.left)
                && isBalanced(root.right);
    }

    public int height(TreeNode node) {

        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }
}
