class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0,r=0,ans=0;
        HashMap<Character,Integer> map=new HashMap<>();
        while(r<s.length()){
            if(!map.containsKey(s.charAt(r))){
                map.put(s.charAt(r),r);
                ans=Math.max(ans,(r-l+1));
            }
            else{
                int temp=map.get(s.charAt(r))+1;
                while(l < temp ){
                map.remove(s.charAt(l));
                l++;
                }
            }
            map.put(s.charAt(r),r);
            r++;
        }
        return ans;
    }
}
