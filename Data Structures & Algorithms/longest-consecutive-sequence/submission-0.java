class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0) return 0;
        HashSet<Integer> set = new HashSet<>();
        int maxLen=0;
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int cnt=0,x=0;
        
        for(int i:set){
            cnt=0;
            if(!set.contains(i-1)){
                cnt++;
                x=i;
                while(set.contains(x+1)){
                    cnt++;
                    x++;
                }
                maxLen=Math.max(maxLen,cnt);
            }
        }

        return maxLen;
        
    }
}
