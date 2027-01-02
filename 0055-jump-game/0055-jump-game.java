class Solution {
    public boolean Solve(int[] nums , int p , int[] dp){
        if(p==nums.length-1) return true;
        if(p>=nums.length) return false;
        
        if(dp[p]!=-1) 
        {
            if(dp[p] == 0) return false;
            else return true;
        }
        for(int j = 1 ; j <= nums[p] ; j++){
            if(Solve(nums, p+j , dp)) return (dp[p] = 1) == 1;
        }
        dp[p] = 0;
        return false;
    }
    public boolean canJump(int[] nums) {
        int dp[] = new int[nums.length];
        Arrays.fill(dp , -1);
        return Solve(nums , 0 , dp);
    }
}