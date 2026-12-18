class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        combine(0,nums,target,ans,temp);
        return ans;
        
    }


    public static void combine(int i,int[] nums,int target,List<List<Integer>> ans,List<Integer> temp){
       if(i==nums.length){
           
            return;
       } 
        if(0==target){
                ans.add(new ArrayList<>(temp));
                return;
            }

        if(target>=nums[i]){
            temp.add(nums[i]);
            combine(i,nums,target-nums[i],ans,temp);
            temp.remove(temp.size()-1);
    }

    combine(i+1,nums,target,ans,temp);
}


}
