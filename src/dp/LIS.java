package dp;

public class LIS {

    public int findLIS(int[] prices) {

        int n = prices.length;

        int[] dp = new int[n];

        for (int i = 0; i < n; i++) {
            dp[i] = 1;
        }

        for (int i = 1; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (prices[i] > prices[j]
                        && dp[i] < dp[j] + 1) {

                    dp[i] = dp[j] + 1;
                }
            }
        }

        int maxLength = 0;

        for (int length : dp) {

            if (length > maxLength) {
                maxLength = length;
            }
        }

        return maxLength;
    }
}