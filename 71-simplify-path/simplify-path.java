class Solution {
    public String simplifyPath(String path) {
        Stack<String> st=new Stack<>();
        
        String arr[]=path.split("/");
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
        for(String i:st){
            sb.append("/");
            sb.append(i);
        }
        return sb.length()==0?"/":sb.toString();
    }
}