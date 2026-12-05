class Solution {
    int[] dp;

    public int minCostClimbingStairs(int[] cost) {
        dp = new int[cost.length];

        java.util.Arrays.fill(dp, -1);

        return Math.min(solve(cost, 0), solve(cost, 1));
    }

    private int solve(int[] cost, int index) {

        if (index >= cost.length) {
            return 0;
        }

        if (dp[index] != -1) {
            return dp[index];
        }

        int oneStep = solve(cost, index + 1);
        int twoStep = solve(cost, index + 2);

        dp[index] = cost[index] + Math.min(oneStep, twoStep);

        return dp[index];
    }
}