class Solution {
    public String decodeString(String s) {
        Stack<Integer> stn=new Stack<>();
        Stack<String> str=new Stack<>();
        String curr="";
        int num=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                num=num*10+(ch-'0');
            }else if(ch=='['){
                stn.push(num);
                str.push(curr);
                num=0;
                curr="";
            }else if(ch==']'){
                
                String prev=str.pop();
                int rep=stn.pop();
                String temp="";
                for(int j=0;j<rep;j++){
                    temp=temp+curr;
                }
                curr=prev+temp;
            }else{
                curr+=ch;
            }
        }
        return curr;
    }
}