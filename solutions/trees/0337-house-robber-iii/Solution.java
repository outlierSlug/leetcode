class Solution {
    public int rob(TreeNode root) {
        int[] result = dfs(root);
        return Math.max(result[0], result[1]);
    }

    // Returns an int[] pair of:
    // {best loot from node's subtree if node is robbed, best loot from node's subtree if node is not robbed}
    private int[] dfs(TreeNode node) {
        if (node == null) return new int[]{0, 0};

        // Postorder: get children's pairs first
        int[] left = dfs(node.left);
        int[] right = dfs(node.right);

        // Rob current node: node.val + left.skipNode + right.skipNode
        int robNode = node.val + left[1] + right[1];

        // Skip current node: Take sum of the max of rob/skip left and right node
        int skipNode = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);

        // Return tuple of {robNode, skipNode}
        return new int[]{robNode, skipNode};
    }
}

/**
 * Definition for a binary tree node.
 */
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}