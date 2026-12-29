class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            // int val=Integer.valueOf(tokens[i]);
            if(!tokens[i].equals("*") && !tokens[i].equals("+") && !tokens[i].equals("-") && !tokens[i].equals("/")){
                st.push(Integer.valueOf(tokens[i]));
            }else if(tokens[i].equals("+")){
                int val1=st.pop();
                int val2=st.pop();
                int add=val1+val2;
                st.push(add);
            }else if(tokens[i].equals("*")){
                int val1=st.pop();
                int val2=st.pop();
                int sub=val2*val1;
                st.push(sub);
            }else if(tokens[i].equals("/")){
                int val1=st.pop();
                int val2=st.pop();
                int div=val2/val1;
                st.push(div);
            }else if(tokens[i].equals("-")){
                int val1=st.pop();
                int val2=st.pop();
                int sub=val2-val1;
                st.push(sub);
            }
        }
        return st.peek();
    }
}