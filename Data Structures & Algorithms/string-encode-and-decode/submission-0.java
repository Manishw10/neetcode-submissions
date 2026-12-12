class Solution {

    public String encode(List<String> strs) {
        StringBuilder res=new StringBuilder();
        for(String str:strs){
            res.append(str.length()+"#"+str);
        }
        System.out.print(res);
        String s=new String(res);
        return s;
    }

    public List<String> decode(String str) {
        List<String>ans= new ArrayList<String>();
        int i=0,j=0,length=0;
        while(i<str.length()){
            j=i;
            while((str.charAt(j))!='#')
            {
                j++;
            }
            // System.out.println(str.substring(i,j));
            length=Integer.parseInt(str.substring(i,j));
            // System.out.println(length);
            ans.add(str.substring(j+1,j+length+1));
            i=j+length+1;;

        }   
        return ans;
    }
}
