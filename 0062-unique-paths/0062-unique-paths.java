class Solution {
    public int Solve(int m , int n , int i , int j , int[][]dp)
    {
        if(i< 0 || i>=n || j < 0 || j >= m) return 0;
        
        if(i == n-1 && j == m-1) return 1;

        if(dp[j][i]!=-1) return dp[j][i];
 
        return  dp[j][i] = Solve(m , n , i+1 , j , dp ) + Solve( m , n , i , j+1 , dp );
    }
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i] , -1);
        }
        return Solve(m , n , 0 , 0 , dp);
    }
}