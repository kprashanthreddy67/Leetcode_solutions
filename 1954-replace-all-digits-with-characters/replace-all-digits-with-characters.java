class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                sb.append(ch);
            }else{
                char ch1=s.charAt(i-1);
                int val=ch-'0';
                char res=(char)(ch1+val);
                sb.append(res);
            }
        }
        return sb.toString();
    }
}