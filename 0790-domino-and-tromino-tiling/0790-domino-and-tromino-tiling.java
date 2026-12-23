class Solution {
    private static final int MOD = 1_000_000_007;
    public int Solve(int n , int[]dp){
        if(n<=0) return 0;
        if(n == 1) return 1;
        if(n==2) return 2;
        if(n == 3) return 5;
        if(dp[n] != -1) return dp[n];
        long ways = (2L * Solve(n - 1 , dp) + Solve(n - 3  , dp)) % MOD;
        return dp[n] = (int) ways;
    }
    public int numTilings(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp , -1);
        return Solve(n , dp);
    }
}