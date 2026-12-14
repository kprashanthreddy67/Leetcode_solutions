class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        int open=0;
        int close=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                st.push(ch);
                sb.append(ch);
            }else if(ch=='('){
                open++;
                sb.append(ch);

            }else if(ch==')'){
                if(open>0){
                    sb.append(')');
                    open--;
                }
                
            }
        }
        for(int i=sb.length()-1;i>=0;i--){
            if(sb.charAt(i)=='('  && open>0){
                open--;
                sb.deleteCharAt(i);
            }
        }
        if(sb.length()==0){
            return "";
        }
        return sb.toString();
    }
}