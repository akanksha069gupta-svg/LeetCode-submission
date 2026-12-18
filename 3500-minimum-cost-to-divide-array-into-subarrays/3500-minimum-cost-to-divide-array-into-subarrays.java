class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] preNum = new long[n + 1];
        long[] preCost = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            preNum[i] = preNum[i - 1] + nums[i - 1];
            preCost[i] = preCost[i - 1] + cost[i - 1];
        }

        long totalCost = preCost[n];

        long[] dp = new long[n + 1];

        // Base cost: every element belongs to at least subarray 1
        dp[0] = k * totalCost;

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;

            for (int j = 0; j < i; j++) {

                long numSum = preNum[i];
                long costSum = preCost[i] - preCost[j];

                long currCost = numSum * costSum;

                // Starting a new subarray increases the
                // subarray index for all remaining elements
                long extraCost = 0;

                if (j > 0) {
                    extraCost = k * (totalCost - preCost[j]);
                }

                dp[i] = Math.min(
                    dp[i],
                    dp[j] + currCost + extraCost
                );
            }
        }

        return dp[n];
    }
}