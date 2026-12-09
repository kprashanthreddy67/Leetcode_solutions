class Solution {
    public int[] getAverages(int[] nums, int k) {
        long[] ans=new long[nums.length];
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            ans[i]=sum;
        }
        int res[]=new int[nums.length];
        Arrays.fill(res,-1);
        int l=0;
        for(int i=k;i<nums.length-k;i++){
            long cnt=ans[i+k];
            if(i-k-1>=0){
                cnt-=ans[i-k-1];
            }
            res[i]=(int)((cnt)/(2L*k+1));
        }
        return res;
    }
}