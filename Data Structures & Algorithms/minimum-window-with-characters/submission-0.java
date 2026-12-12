class Solution {
    public String minWindow(String s, String t) {
        int l=0,r=0,minLen=Integer.MAX_VALUE,start=-1,cnt=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<t.length();i++){
            map.put(t.charAt(i),map.getOrDefault(t.charAt(i),0)+1);
        }

        while(r<s.length()){
            if(map.getOrDefault(s.charAt(r),0)>0){
                cnt++;
            
                while(cnt==t.length()){
                    
                    if((r-l+1)<minLen){
                        minLen=r-l+1;
                        start=l;
                    }
                    map.put(s.charAt(l),map.getOrDefault(s.charAt(l),0)+1);
                    if(map.getOrDefault(s.charAt(l),0)>0){
                        cnt--;
                    }
                    l++;
                }
            }
                 map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)-1);
                 r++;
            }
        
         return start==-1 ?"":s.substring(start,start+minLen);

    }
}
