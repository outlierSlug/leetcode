class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }
    
    // Builds a height-balanced BST from a sorted array nums[lo..hi] and returns its root.
    private TreeNode build(int[] nums, int lo, int hi) {
        if (hi < lo) return null;

        // Divide: the middle element becomes the root
        int mid = lo + (hi - lo) / 2;
        TreeNode root = new TreeNode(nums[mid]);

        // Conquer/Combine: Build the left and right subtrees of root
        root.left = build(nums, lo, mid - 1);
        root.right = build(nums, mid + 1, hi);

        return root;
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