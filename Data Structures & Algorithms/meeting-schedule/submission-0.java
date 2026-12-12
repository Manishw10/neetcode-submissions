/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
            Comparator<Interval> comparator=new Comparator<Interval>(){
                  public int compare(Interval e1, Interval e2) {
                    return Integer.compare(e1.start, e2.start);
                }
            };
            Collections.sort(intervals,comparator);
            for(int i=1;i<intervals.size();i++){
                if(intervals.get(i-1).end>intervals.get(i).start){
                    return false;
                }
            } 
            return true;   
    }
}
