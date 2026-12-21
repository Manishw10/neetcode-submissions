class Solution {
    public int climbStairs(int n) {
        int prev2=1,prev=2,curr=0;
        if(prev2==n) return prev2;
        for(int i=3;i<=n;i++){
            curr=prev2+prev;
            prev2=prev;
            prev=curr;
        }
        return prev;
        
    }
}
