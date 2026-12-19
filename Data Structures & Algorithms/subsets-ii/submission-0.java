class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
         Set<List<Integer>> ans=new HashSet<>();
        Arrays.sort(nums);
        
        for(int num=0;num<Math.pow(2,nums.length);num++)
        {
             ArrayList<Integer> temp=new ArrayList<>();
            for(int i=0;i<nums.length;i++){
               
                if((num&(1<<i))!=0){
                    temp.add(nums[i]);
                    
                }
            }
            ans.add(temp);
        }
         List<List<Integer>> res=new ArrayList<>(ans);

        return res;
    }
}
