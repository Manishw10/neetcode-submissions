class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,ArrayList<String>> map=new HashMap<>();
        for(String str:strs){
            char[] temp=str.toCharArray();
            Arrays.sort(temp);
            String key=new String(temp);
            map.putIfAbsent(key,new ArrayList<>());
            
            map.get(key).add(str);
        }
        return map.values()
        .stream()
        .collect(Collectors.toList());
        
    }
}
