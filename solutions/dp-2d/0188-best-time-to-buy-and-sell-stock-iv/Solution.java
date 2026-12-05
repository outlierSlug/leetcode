import java.util.Arrays;

class Solution {
    public int maxProfit(int k, int[] prices) {
        // buy[t]:  best balance while holding the t-th share
        // sell[t]: best balance after completing the t-th transaction
        // sell[0] = 0 is the base: no transactions, no profit
        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];

        // Holding a share isn't possible before any purchase
        Arrays.fill(buy, Integer.MIN_VALUE);

        for (int p : prices) {
            // Walk the chain buy[1] -> sell[1] -> buy[2] -> ... -> sell[k]:
            // each state either stays as is or advances from the previous state today
            for (int t = 1; t <= k; t++) {
                buy[t] = Math.max(buy[t], sell[t - 1] - p);   // buy the t-th share using profit from t - 1 transactions
                sell[t] = Math.max(sell[t], buy[t] + p);      // sell the t-th share
            }
        }

        // Covers using fewer than k transactions, since skipping a step is always allowed
        return sell[k];
    }
}