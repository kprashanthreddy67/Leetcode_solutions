class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ans=new ArrayList<>();
        int i=0;
        int stream=1;
        while(i<target.length && stream<=n){
            ans.add("Push");
            if(stream==target[i]){
                i++;
                stream++;
            }else{
                ans.add("Pop");
                stream++;
            }
            
        }
        return ans;
    }
}