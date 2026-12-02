class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;

        // dp[i][j] = the minimum path sum from (i, j) to the bottom
        // with the extra bottom row all zeroes as a base case
        int[][] dp = new int[n + 1][n];

        // Bottom-up tabulation, each row only depends on the row below it
        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                // Take the min of the three cells below the current cell 
                int best = dp[i + 1][j];  // below-middle, always exists
                if (j > 0) best = Math.min(best, dp[i + 1][j - 1]);  // below-left
                if (j < n - 1) best = Math.min(best, dp[i + 1][j + 1]);  // below-right
                dp[i][j] = matrix[i][j] + best;
            }
        } 
        
        // The result is the min value in dp[0][j], the top row of the matrix
        int result = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            result = Math.min(result, dp[0][j]);
        }
        return result;
    }
}