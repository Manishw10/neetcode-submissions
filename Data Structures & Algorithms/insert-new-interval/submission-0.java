class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        int i=0;
        ArrayList<Integer> temp;
        while(i<intervals.length && intervals[i][1]<newInterval[0]){
            temp=new ArrayList<>();
            temp.add(intervals[i][0]);
            temp.add(intervals[i][1]);
            ans.add(temp);
            i++;
        }
        while(i<intervals.length && intervals[i][0]<=newInterval[1]){
            newInterval[0]=Math.min(intervals[i][0],newInterval[0]);
            newInterval[1]=Math.max(intervals[i][1],newInterval[1]);
            i++;
        }
         temp=new ArrayList<>();
            temp.add(newInterval[0]);
            temp.add(newInterval[1]);
            ans.add(temp);
           
            while(i<intervals.length){
                temp=new ArrayList<>();
            temp.add(intervals[i][0]);
            temp.add(intervals[i][1]);
            ans.add(temp);
            i++; 
            }

            

             int[][] arr = ans.stream()
        .map(row -> row.stream()
                .mapToInt(Integer::intValue)
                .toArray())
        .toArray(int[][]::new);

            
            
        return arr;
        
    }
}
