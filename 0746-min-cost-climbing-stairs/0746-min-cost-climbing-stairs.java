class Solution {

    public int Solve(int[] cost , int i , int[] dp)
    {

        if(i>=cost.length) return 0;
        
        if(dp[i]!=-1) return dp[i];
        
        return  dp[i] = cost[i]+Math.min(Solve(cost , i+1 , dp) , Solve(cost , i+2 , dp));

    }
    public int minCostClimbingStairs(int[] cost) {   
        int dp[] = new int[cost.length];      
        Arrays.fill(dp , -1);
        return  Math.min(Solve(cost , 0 , dp) , Solve(cost , 1 , dp));
    }
}