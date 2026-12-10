class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String val=tokens[i];
            if(!val.equals("+") && !val.equals("-") && !val.equals("*") && !val.equals("/")){
                st.push(Integer.parseInt(val));
            }else  if(val.equals("+")){
                int val1=st.pop();
                int val2=st.pop();
                int res=val1+val2;
                st.push(res);
            }else if(val.equals("*")){
                int mul1=st.pop();
                int mul2=st.pop();
                int res1=mul1*mul2;
                st.push(res1);
            }else if(val.equals("/")){
                int div1=st.pop();
                int div2=st.pop();
                int res2=div2/div1;
                st.push(res2);
            }else if(val.equals("-")){
                int sub1=st.pop();
                int sub2=st.pop();
                int res3=sub2-sub1;
                st.push(res3);
            }
        }
        return st.peek();
    }
}