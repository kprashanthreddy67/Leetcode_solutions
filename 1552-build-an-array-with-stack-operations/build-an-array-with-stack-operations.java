class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans=new ArrayList<>();
        int streak=1;
        int i=0;
        while(i<target.length && streak<=n){
            ans.add("Push");
            if(target[i]==streak){
                
                i++;
                streak++;
            }else{
                ans.add("Pop");
                streak++;
            }
        }
        return ans;
    }
}