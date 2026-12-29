import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            pre[v] |= (1 << u);
        }

        int size = 1 << n;
        long[] dp = new long[size];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 &&
                    (mask & pre[i]) == pre[i]) {

                    int newMask = mask | (1 << i);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + (long) score[i] * pos
                    );
                }
            }
        }

        return (int) dp[size - 1];
    }
}