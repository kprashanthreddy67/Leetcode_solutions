class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            // while(!st.isEmpty()){
                // char ch1=st.peek();
                if(!st.isEmpty() && (Math.abs(ch-st.peek())==1 || Math.abs(ch-st.peek())==25)){
                    st.pop();
                }else{
                    st.push(ch);
                    
                }
            // }
            // st.push(ch);
        }
        StringBuilder sb=new StringBuilder();
        for(char ch:st){
            sb.append(ch);
        }
        return (sb.length()==0)?"":sb.toString();
    }
}