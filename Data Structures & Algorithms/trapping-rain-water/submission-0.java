class Solution {
    public int trap(int[] height) {

        int l=0, r=height.length-1, maxL=height[0];
        int ans=0,temp=0, maxR=height[height.length-1];
        while(l<=r){
            if(maxL<=maxR){
                temp=Math.min(maxL,maxR)-height[l];
                if(temp>0){
                    ans+=temp;
                }
                maxL=Math.max(maxL,height[l]);
                l++;
            }
            else{
                 temp=Math.min(maxL,maxR)-height[r];
                if(temp>0){
                    ans+=temp;
                }
                maxR=Math.max(maxR,height[r]);
                r--;
            }
        }
        return ans;
        
    }
}
