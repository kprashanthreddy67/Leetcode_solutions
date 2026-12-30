class Solution {
    public boolean check(Stack<Character> st,String s,String part){
        Stack<Character> temp=(Stack<Character>) st.clone();
        for(int i=part.length()-1;i>=0;i--){
            char ch=part.charAt(i);
            if(temp.peek()!=ch){
                return false;
            }
            temp.pop();
        }
        return true;
    }
    public String removeOccurrences(String s, String part) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            st.push(ch);
            if(st.size()>=part.length() && check(st,s,part)==true){
               for(int j=0;j<part.length();j++){
                 st.pop();
               }
            }
        }
        StringBuilder sb=new StringBuilder();
        for(char i:st){
            sb.append(i);
        }
        return sb.toString();
    }
}