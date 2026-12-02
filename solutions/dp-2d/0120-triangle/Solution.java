import java.util.List;

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();

        // dp[i][j] = min path sum from (i, j) to the bottom.
        // The extra row n is all zeroes and serves as the base case.
        int[][] dp = new int[n + 1][n + 1];

        // Bottom-up tabulation: each row only depends on the row below it
        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                dp[i][j] = triangle.get(i).get(j) + Math.min(dp[i + 1][j], dp[i + 1][j + 1]);
            }
        }

        // Return the min path sum from the top
        return dp[0][0];
    }
}