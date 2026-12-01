class Solution {
    public int minAddToMakeValid(String s) {
        int open=0;
        int close=0;
        int answer=0;
        for(int i=0;i<s.length();i++){

            char ch=s.charAt(i);
            if(ch=='('){
                open++;
            }else{
                if(close<open){
                    // close++;
                    open--;
                }else{
                    answer++;
                }
            }
        }
        int ans=answer+open;
        return ans;
    }
}