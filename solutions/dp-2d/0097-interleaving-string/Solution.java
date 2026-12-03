class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();

        if (m + n != s3.length()) return false;

        // dp[i][j] = is there some combination of s1[0..i) and s2[0..j) that matches s3[0..i+j)
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;  // empty string is vacuously true (matched by two empty prefixes)

        // Top-down, left to right tabulation
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 && j == 0) continue;

                // Get the index of the next character to match from s3
                int k = i + j - 1;

                // Potentially match next character from s1 (from cell above)
                boolean fromAbove = i > 0 && dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(k);
                
                // Potentially match next character from s2 (from cell adjacent-left)
                boolean fromLeft = j > 0 && dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(k);
                
                dp[i][j] = fromAbove || fromLeft;
            }
        }

        return dp[m][n];
    }
}