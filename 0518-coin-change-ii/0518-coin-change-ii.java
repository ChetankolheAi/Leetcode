class Solution {
   
     public int Solve(int[] coins, int amount, int i, int[][] dp) {

        if(amount == 0){
            return 1;
        }

        if(i < 0)
            return 0;

        if(dp[i][amount] != -1){
            return dp[i][amount];
        }

        int take = 0;

        if(coins[i] <= amount) {

            take = Solve(coins, amount - coins[i], i, dp);

        }

        int notTake = Solve(coins, amount, i - 1, dp);

        return dp[i][amount] = take+notTake;
    }
    public int change(int amount, int[] coins) {
         int[][] dp = new int[coins.length][amount + 1];

        for(int[] row : dp)
            Arrays.fill(row, -1);

        return Solve(coins, amount, coins.length - 1, dp);

        
    }
}