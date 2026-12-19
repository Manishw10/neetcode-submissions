class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans=new ArrayList<>();
        List<String> temp=new ArrayList<>();
        List<Integer> left=new ArrayList<>(Collections.nCopies(n,0));
        List<Integer> upDiagonal=new ArrayList<>(Collections.nCopies(2*n+1,0));
        List<Integer> downDiagonal=new ArrayList<>(Collections.nCopies(2*n+1,0));
         String s= ".".repeat(n);

         for(int i=0;i<n;i++){
            temp.add(s);
         }
         NQueen(0,n,ans,temp,left,upDiagonal,downDiagonal);
         return ans;

    }
         public static void NQueen(int col,int n,List<List<String>> ans, List<String> temp,
         List<Integer> left,List<Integer>upDiagonal,List<Integer> downDiagonal){
            if(col==n){
                ans.add(new ArrayList<>(temp));
                return;
            }

            for(int row=0;row<n;row++){
                if(left.get(row)==0 && upDiagonal.get(row+col)==0 && downDiagonal.get(n-1+row-col)==0){
                    left.set(row,1);
                    downDiagonal.set(n-1+row-col,1);
                    upDiagonal.set(row+col,1);
                    String s=temp.get(row);
                    char[] arr=s.toCharArray();
                    arr[col]='Q';
                    temp.set(row,new String(arr));
                    NQueen(col+1,n,ans,temp,left,upDiagonal,downDiagonal);
                    left.set(row,0);
                    downDiagonal.set(n-1+row-col,0);
                    upDiagonal.set(row+col,0);
                    String ss=temp.get(row);
                    char[] ar=s.toCharArray();
                    ar[col]='.';
                    temp.set(row,new String(ar));


                }
            }
        
    }
}
