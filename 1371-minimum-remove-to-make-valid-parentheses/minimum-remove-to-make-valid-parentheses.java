class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        int open=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                sb.append(ch);
                
            }else if(ch=='('){
                sb.append('(');
                open++;
            }else if(ch==')'){
                if(open>0){
                    sb.append(')');
                    open--;
                }
            }

        }
        for(int i=sb.length()-1;i>=0;i--){
            if(sb.charAt(i)=='(' && open>0){
                sb.deleteCharAt(i);
                open--;
            }
        }
        return sb.toString();
    }
}