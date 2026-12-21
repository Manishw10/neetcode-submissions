class Solution {
    public int rob(int[] nums) {
        int[] dp=new int[nums.length];
        dp[0]=nums[0];
        int n=nums.length;
        for(int i=1;i<nums.length;i++){
            int take=nums[i];
            if(i>1) take+=dp[i-2];
            int nottake=dp[i-1];
            dp[i]=Math.max(take,nottake);

        }
        return dp[n-1];
        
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
