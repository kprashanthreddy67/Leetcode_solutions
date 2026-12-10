class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String val=tokens[i];
            if(!val.equals("+") && !val.equals("-") && !val.equals("*") && !val.equals("/")){
                st.push(Integer.valueOf(val));
            }else if(val.equals("+")){
                int val1=st.pop();
                int val2=st.pop();
                int add=val1+val2;
                st.push(add);
            }else if(val.equals("-")){
                int sub1=st.pop();
                int sub2=st.pop();
                int sub3=sub2-sub1;
                st.push(sub3);
            }else if(val.equals("*")){
                int mul1=st.pop();
                int mul2=st.pop();
                int mul3=mul1*mul2;
                st.push(mul3);

            }else if(val.equals("/")){
                int div1=st.pop();
                int div2=st.pop();
                int div3=div2/div1;
                st.push(div3);
            }
        }
        return st.peek();
    }
}