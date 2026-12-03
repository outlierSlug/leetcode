class Solution {
    public int maximalSquare(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        // dp[i][j] = longest side length of square with bottom right corner at (i - 1, j - 1) 
        int[][] dp = new int[m + 1][n + 1];

        // Top-down, left to right tabulation
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (matrix[i - 1][j - 1] == '0') {
                    dp[i][j] = 0;
                    continue;
                }

                // dp[i][j] = 1 + min(left, up, diag)
                dp[i][j] = 1 + Math.min(dp[i][j - 1], Math.min(dp[i - 1][j], dp[i - 1][j - 1]));
            }
        }

        // Get the longest side length in the dp table and return the area
        int sideLength = Integer.MIN_VALUE;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                sideLength = Math.max(sideLength, dp[i][j]);
            }
        }
        return sideLength * sideLength;
    }
}