class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        // dp[i][j] = unique paths from (i, j) to the destination
        // Extra bottom row and rightmost column act as padding of 0s
        int[][] dp = new int[m + 1][n + 1];
        dp[m][n - 1] = 1;

        // Bottom-up, right to left tabulation
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (obstacleGrid[i][j] == 1) {
                    // Obstacle, cannot be part of any valid path
                    dp[i][j] = 0;
                    continue;
                }
                // Sum the number of ways from the adjacent bottom and right cells
                dp[i][j] = dp[i + 1][j] + dp[i][j + 1];
            }
        }

        // The answer is at dp[0][0], the initial starting location
        return dp[0][0];
    }
}