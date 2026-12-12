class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        int l=0,r=0;
        ArrayList<Integer> temp=new ArrayList<>();
        while(r<nums.length){
            pq.add(nums[r]);
            while((r-l+1)>k){
                pq.remove(nums[l]);
                l++;
            }
            if((r-l+1)==k){
                temp.add(pq.peek());
            }
            r++;
        }

        return temp.stream()
                           .mapToInt(Integer::intValue)
                           .toArray();

        
    }
}
