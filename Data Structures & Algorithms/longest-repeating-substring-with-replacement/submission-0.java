class Solution {
    public int characterReplacement(String s, int k) {
        int l=0,r=0,maxFreq=Integer.MIN_VALUE,ans=0;
        HashMap<Character,Integer> map=new HashMap<>();
        while(r<s.length()){
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            maxFreq=Math.max(maxFreq,map.get(s.charAt(r)));
            if((r-l+1)-maxFreq<=k){
                ans=Math.max(ans,(r-l+1));
            }
            else{
                map.put(s.charAt(l),map.getOrDefault(s.charAt(l),0)-1);
                l++;
            }
            r++;
        }

        return ans;
        
    }
}
