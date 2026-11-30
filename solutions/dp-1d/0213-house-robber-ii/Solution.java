import java.util.Arrays;

class Solution {
    public int rob(int[] nums) {
        // Return the max of just the first element (handles single-house case) and the max of the subarrays [0, n - 1) and [1, n)
        return Math.max(nums[0], Math.max(helper(Arrays.copyOfRange(nums, 0, nums.length - 1)), helper(Arrays.copyOfRange(nums, 1, nums.length))));
    }

    // House Robber I helper function 
    private int helper(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        if (n == 1) return nums[0];
        if (n == 2) return Math.max(nums[0], nums[1]);

        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(dp[i - 2] + nums[i], dp[i - 1]);
        }
        return dp[n - 1];
    }
}