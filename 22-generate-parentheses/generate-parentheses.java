class Solution {
    public void check(int open,int close,int n,String s,List<String> ans){
        if(s.length()==(2*n)){
            ans.add(s);
            return;
        }
        if(open<n){
             check(open+1,close,n,s+"(",ans);
        }
        if(close<open){
             check(open,close+1,n,s+")",ans);
        }
        
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
         check(0,0,n,"",ans);
         return ans;
    }
}