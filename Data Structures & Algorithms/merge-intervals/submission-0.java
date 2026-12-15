class Solution {
    public int[][] merge(int[][] intervals) {
       Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int start=0,end=0;
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0;i<intervals.length;i++){
            ArrayList<Integer> temp=new ArrayList<>();
            if(ans.isEmpty() || ans.get(ans.size()-1).get(1)<intervals[i][0]){
                temp.add(intervals[i][0]);
                temp.add(intervals[i][1]);
                ans.add(temp);
            }
            else{
             ans.get(ans.size()-1).set(1,
                    Math.max(ans.get(ans.size()-1).get(1),intervals[i][1]));
                
            }
        }

        return ans.stream().
        map(row->row.stream().mapToInt(Integer::intValue).toArray())
        .toArray(int[][]::new);
        
        
    }
}
