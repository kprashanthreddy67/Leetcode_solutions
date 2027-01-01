class Solution {
    public int countHomogenous(String s) {
        int mod=1000000007;
        int len=1;
        long res=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(i!=0 && s.charAt(i)==s.charAt(i-1)){
                len+=1;
            }else{
                len=1;
            }
            res+=len;
        }
        res=res%mod;
        return (int)res;
    }
}