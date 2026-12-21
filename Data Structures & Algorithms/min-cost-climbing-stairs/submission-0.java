class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp=new int[cost.length+1];
        int n=cost.length;
        int fs=0,sc=0;
        Arrays.fill(dp,-1);
        dp[0]=cost[0];
        dp[1]=cost[1];
        
        for(int i=2;i<=cost.length-1;i++){
           dp[i]=Math.min(dp[i-1],dp[i-2])+cost[i];
        }
        return Math.min(dp[n-1],dp[n-2]);
        
    }
}
