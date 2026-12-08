import java.util.*;

class Solution {

    private static double solve(int[] val, int[] wt, int i,
            int capacity, Integer[] idx, double[][] dp) {

        int n = val.length;

        if (i == n || capacity == 0) {
            return 0.0;
        }

        if (dp[i][capacity] != -1) {
            return dp[i][capacity];
        }

        int curr = idx[i];

        if (wt[curr] <= capacity) {

            return dp[i][capacity] =
                val[curr] + solve(val, wt, i + 1,
                    capacity - wt[curr], idx, dp);
        }

        return dp[i][capacity] =
            (double) val[curr] * capacity / wt[curr];
    }

    public double fractionalKnapsack(int[] val, int[] wt,
                                     int capacity) {

        int n = val.length;

        Integer[] idx = new Integer[n];

        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) ->
            Double.compare(
                (double) val[b] / wt[b],
                (double) val[a] / wt[a]
            )
        );

        double[][] dp = new double[n + 1][capacity + 1];

        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(val, wt, 0, capacity, idx, dp);
    }
}

 //You can cache the results, but it doesn't improve the asymptotic complexity.

//Your recursion already takes \(O(N)\) after sorting.

//Adding DP introduces an additional \(O(N \times Capacity)\) memory allocation.
