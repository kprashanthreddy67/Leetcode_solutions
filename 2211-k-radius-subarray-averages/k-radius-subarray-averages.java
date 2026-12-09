class Solution {
    public int[] getAverages(int[] nums, int k) {
        long arr[]=new long[nums.length];
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            arr[i]=sum;
        }
        int res[]=new int[nums.length];
        Arrays.fill(res,-1);
        for(int i=k;i<nums.length-k;i++){
             long cnt=arr[i+k];
             if(i-k-1>=0){
                cnt-=arr[i-k-1];
             }
             res[i]=(int)((cnt)/(2L*k+1));
        }
        return res;
    }
}