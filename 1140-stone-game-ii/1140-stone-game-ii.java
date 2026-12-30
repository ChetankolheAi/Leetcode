class Solution {

    // 1 = Alice
    // 0 = Bob

    Integer[][][] dp;

    public int Solve(int[] piles, int i, int m, int turn) {

        // Base Case
        if (i >= piles.length) {
            return 0;
        }

        // Memoization Check
        if (dp[i][m][turn] != null) {
            return dp[i][m][turn];
        }

        int sum = 0;

        if (turn == 1) {

            int maxAlice = Integer.MIN_VALUE;

            for (int x = 1; x <= 2*m && i+x <= piles.length; x++) {

                sum += piles[i+x-1];

                int ans = sum + Solve(
                    piles, i+x, Math.max(m, x), 0
                );

                maxAlice = Math.max(maxAlice, ans);
            }

            return dp[i][m][turn] = maxAlice;

        } else {

            int minAlice = Integer.MAX_VALUE;

            for (int x = 1; x <= 2*m && i+x <= piles.length; x++) {

                int ans = Solve(
                    piles, i+x, Math.max(m, x), 1
                );

                minAlice = Math.min(minAlice, ans);
            }

            return dp[i][m][turn] = minAlice;
        }
    }

    public int stoneGameII(int[] piles) {

        int n = piles.length;

        dp = new Integer[n][n+1][2];

        return Solve(piles, 0, 1, 1);
    }
}