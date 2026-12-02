class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // dp[i][j] = minimum path sum from (i, j) to (m - 1, n - 1)
        int[][] dp = new int[m + 1][n + 1];

        // Fill the extra bottom row and right column with Integer.MAX_VALUE, except for one 0 next to the destination
        for (int j = 0; j < n; j++) {
            dp[m][j] = Integer.MAX_VALUE;
        }
        for (int i = 0; i < m; i++) {
            dp[i][n] = Integer.MAX_VALUE;
        }
        dp[m][n - 1] = 0;

        // Bottom-up tabulation, right to left
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                dp[i][j] = grid[i][j] + Math.min(dp[i + 1][j], dp[i][j + 1]);
            }
        }

        // The min path sum starts at the top-left cell
        return dp[0][0];
    }
}