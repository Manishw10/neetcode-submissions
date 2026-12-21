class Solution {
    public int rob(int[] nums) {
        int[] dp=new int[nums.length];
        Arrays.fill(dp,-1);
        return solve(nums.length-1,nums,dp);
        
    }

    public static int solve(int i,int[] nums,int[] dp){
        if(i==0) return nums[0];
        if(i<0) return 0;
        if(dp[i]!=-1) return dp[i];
        int take=nums[i]+solve(i-2,nums,dp);
        int nottake=0+solve(i-1,nums,dp);
        return dp[i]=Math.max(take,nottake);
    }
}
