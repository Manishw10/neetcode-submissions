class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(stack.isEmpty()){
                if(s.charAt(i)!=')' || s.charAt(i)!=']' || s.charAt(i)!='}'){
                    stack.add(s.charAt(i));
                }
                else{
                    return false;
                }
            }
            else if(s.charAt(i)==')'){
                if(stack.pop()=='('){
                    continue;
                 }
                 else{
                     return false;
                }

            }
            else if(s.charAt(i)=='}'){
                if(stack.pop()=='{'){
                    continue;
                 }
                 else{
                     return false;
                }

            }
            else if(s.charAt(i)==']'){
                if(stack.pop()=='['){
                    continue;
                 }
                 else{
                     return false;
                }

            }
            else{
                stack.add(s.charAt(i));
            }
        }
        if(!stack.isEmpty()){
            return false;
        }         
        else{
            return true;
        }
    }
}
