class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of longest arithmetic subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        int streak = 1;
        long prevDiff = 0;
        int ans = 1;

        for (int i = 1; i < n; i++) {
            long diff = (long) nums[i] - nums[i - 1];
            if (i == 1 || diff == prevDiff) {
                streak++;
            } else {
                streak = 2;
            }
            prevDiff = diff;
            left[i] = streak;
            ans = Math.max(ans, left[i]);
        }

        // right[i]: length of longest arithmetic subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        streak = 1;
        prevDiff = 0;

        for (int i = n - 2; i >= 0; i--) {
            long diff = (long) nums[i + 1] - nums[i];
            if (i == n - 2 || diff == prevDiff) {
                streak++;
            } else {
                streak = 2;
            }
            prevDiff = diff;
            right[i] = streak;
            ans = Math.max(ans, right[i]);
        }

        // Try replacing at most one element at index i
        for (int i = 0; i < n; i++) {
            // Extend left subarray by 1 (including replacing nums[n - 1])
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            // Extend right subarray by 1 (including replacing nums[0])
            if (i + 1 < n) {
                ans = Math.max(ans, 1 + right[i + 1]);
            }
            // Bridge nums[i - 1] and nums[i + 1] by replacing nums[i]
            if (i > 0 && i + 1 < n) {
                long gap = (long) nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    long d = gap / 2;
                    int leftLen = (i >= 2 && (long) nums[i - 1] - nums[i - 2] == d)
                            ? left[i - 1]
                            : 1;
                    int rightLen = (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d)
                            ? right[i + 1]
                            : 1;
                    ans = Math.max(ans, leftLen + 1 + rightLen);
                }
            }
        }

        return ans;
    }
}