class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<num.length();i++){
            int val=num.charAt(i)-'0';
            while(!st.isEmpty() && k>0 && val<st.peek()){
                st.pop();
                k--;
            }
            st.push(val);
        }
        while(!st.isEmpty()&& k>0){
            st.pop();
            k--;
        }
        StringBuilder sb=new StringBuilder();
        for(int val:st){
            sb.append(val);
        }
        while(!sb.isEmpty() && sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }
        return (sb.isEmpty())?"0":sb.toString();

    }
}