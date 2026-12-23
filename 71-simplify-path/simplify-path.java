class Solution {
    public String simplifyPath(String path) {
        String arr[]=path.split("/");
        Stack<String> st=new Stack<>();
        for(int i=0;i<arr.length;i++){
            String ch=arr[i];
            if(arr[i].equals("..")){
                // st.pop();
                if(!st.isEmpty()){
                    st.pop();
                }
            }
            
            else if(arr[i].equals("") || arr[i].equals(".")){
                continue;
            }else{
                st.push(ch);
            }
           
        }
        StringBuilder sb=new StringBuilder();
        for(String i:st){
            sb.append("/");
            sb.append(i);
        }
        return (sb.length()==0)?"/":sb.toString();
    }
}