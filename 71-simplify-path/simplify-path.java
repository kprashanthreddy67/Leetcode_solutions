class Solution {
    public String simplifyPath(String path) {
        String arr[]=path.split("/");
        Stack<String> st=new Stack<>();
        for(int i=0;i<arr.length;i++){
            String val=arr[i];
            if(val.equals("..")){
                if(!st.isEmpty()){
                    st.pop();
                }
            }else if(val.equals(".") || val.equals("")){
                continue;
            }else{
                st.push(val);
            }
        }
        StringBuilder sb=new StringBuilder();
        for(String ch:st){
            sb.append("/");
            sb.append(ch);
        }
        return (sb.length()==0)?"/":sb.toString();
    }
}