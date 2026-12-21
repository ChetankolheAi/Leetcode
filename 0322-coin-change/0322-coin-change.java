
class Solution {

    public int Solve(int[] coins, int amount, int i, int[][] dp) {

        if(amount == 0)
            return 0;

        if(i < 0)
            return Integer.MAX_VALUE;

        if(dp[i][amount] != -1)
            return dp[i][amount];

        int take = Integer.MAX_VALUE;

        if(coins[i] <= amount) {

            int result = Solve(coins, amount - coins[i], i, dp);

            if(result != Integer.MAX_VALUE)
                take = 1 + result;
        }

        int notTake = Solve(coins, amount, i - 1, dp);

        return dp[i][amount] = Math.min(take, notTake);
    }

    public int coinChange(int[] coins, int amount) {

        int[][] dp = new int[coins.length][amount + 1];

        for(int[] row : dp)
            Arrays.fill(row, -1);

        int ans = Solve(coins, amount, coins.length - 1, dp);

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
