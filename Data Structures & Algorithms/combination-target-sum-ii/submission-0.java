class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) 
    {
         List<List<Integer>> set =new ArrayList<>();
        ArrayList<Integer> temp=new ArrayList<>();
        Arrays.sort(candidates);
        
       combination(0,candidates,target,set,temp);
       List<List<Integer>> ans=new ArrayList<>(set);
        return ans;
    }

    public static void combination(int ind,int[] candidates,int target, List<List<Integer>> ans, List<Integer> ds){
       
            if(target==0){
                ans.add(new ArrayList<>(ds));
                return;
            }
            
           
        

        for(int i=ind;i<candidates.length;i++){

            if(i>ind && candidates[i] == candidates[i-1]) continue;
            
            if(target < candidates[i]) break;
           
            ds.add(candidates[i]);
            combination(i+1,candidates,target-candidates[i],ans,ds);
            ds.remove(ds.size()-1);

            
        }
       
          
        
    }

    
}