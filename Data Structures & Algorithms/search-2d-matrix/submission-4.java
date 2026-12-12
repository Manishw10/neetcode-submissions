class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int top=0,bot=matrix.length-1,mid=0;
        while(top<=bot){
             mid=top+(bot-top)/2;
            
             if(target==matrix[mid][0]){ return true;}
            else if(target<matrix[mid][0]){
                bot=mid-1;
            }
            else if(target==matrix[mid][matrix[mid].length-1]) return true;
            else if(target>matrix[mid][matrix[mid].length-1]){
                top=mid+1;
            }
            else{
                break;
            }
        }
        top=0;
        bot=matrix[mid].length-1;
         System.out.println(mid);
        while(top<=bot){
            int x=top+(bot-top)/2;
            System.out.println(x);
            if(matrix[mid][x]==target){
                return true;
            }
            else if(target<matrix[mid][x]){
                bot=x-1;
            }
            else{
                top=x+1;
            }
        }
        return false;
        
    }
}
