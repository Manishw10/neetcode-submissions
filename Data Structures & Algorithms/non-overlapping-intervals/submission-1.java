class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
         Data[] data=new Data[intervals.length];
        for(int i=0;i<intervals.length;i++){
           data[i]=new Data(intervals[i][0],intervals[i][1],i+1);
        }
        Arrays.sort(data,Comparator.comparingInt(Data::getEnd));
        int nonOver=data[0].end,cnt=0;
        for(int i=1;i<intervals.length;i++){
            if(data[i].start>=nonOver){
                
                nonOver=intervals[i][1];
            }
            else{
                cnt++;
            }
           
        }
        return cnt;
        
        
    }

    class Data{
        int start;
        int end;
        int pos;

        Data(int s, int e,int p){
            start=s;
            end=e;
            pos=p;
        }
        int getEnd(){
            return this.end;
        }
    }
}
