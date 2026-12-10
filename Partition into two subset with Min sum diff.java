class Solution {
    public int minDifference(int arr[]) {

        int n = arr.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        int[][] dp = new int[n + 1][sum / 2 + 1];

        // Initialization
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }

        for (int j = 1; j <= sum / 2; j++) {
            dp[0][j] = 0;
        }

        // DP
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum / 2; j++) {

                if (arr[i - 1] <= j) {
                    dp[i][j] = Math.max(
                        dp[i - 1][j],
                        dp[i - 1][j - arr[i - 1]]
                    );
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        // Minimum difference
        int ans = Integer.MAX_VALUE;

        for (int j = 0; j <= sum / 2; j++) {
            if (dp[n][j] == 1) {
                ans = Math.min(ans, sum - 2 * j);
            }
        }

        return ans;
    }
}
