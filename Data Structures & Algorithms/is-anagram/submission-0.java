class Solution {
    public boolean isAnagram(String s, String t) {
        char[] arr = s.toCharArray();
        Arrays.sort(arr);

        String sortedS = new String(arr);

         char[] arrt = t.toCharArray();
        Arrays.sort(arrt);

        String sortedt = new String(arrt);

        if(sortedS.equals(sortedt)) return true;
        else return false;

        
    }
}
