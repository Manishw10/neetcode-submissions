class Solution {
    public int minEatingSpeed(int[] piles, int h) {
         int max=Integer.MIN_VALUE;
         for(int i=0;i<piles.length;i++){
            max=Math.max(max,piles[i]);
        }
         int low=1,high=max;
        
        while(low<high){
            int mid=low+(high-low)/2;
            int hrs=eatbananas(piles,mid);
            if(hrs>h){
                low=mid+1;
                
            }
            else{
                high=mid;
            }
        }
        return low;

    }
    public static int eatbananas(int[] piles,int hrs){
        int totalhrs=0;
       for(int i=0;i<piles.length;i++){
            
            totalhrs += (piles[i] + hrs - 1) / hrs;
        }
       
        return totalhrs;
    }
    
}
