class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1], Cp = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            Cp[i + 1] = Cp[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            for (int r = l; r < n; r++) {
                long c = P[r + 1] * (Cp[r + 1] - Cp[l]) + (long) k * (Cp[n] - Cp[l]);
                dp[l] = Math.min(dp[l], dp[r + 1] + c);
            }
        }
        return dp[0];
    }
}