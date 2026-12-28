class Solution {
    public boolean ispossible(int[] weights,int days,int mid){
        int temp=0;
        for(int i=0;i<weights.length;i++){
            if(weights[i]>mid){
                return false;
            }
            if(temp+weights[i]>mid){
                days--;
                temp=0;
            }
            temp+=weights[i];
            if(days<=0){
                 return false;
            }
        }
        
        return true;
    }
    public int shipWithinDays(int[] weights, int days) {
        int l=1;
        int r=(int)Math.pow(10,9);
        while(l<=r){
            int mid=l+(r-l)/2;
            if(ispossible(weights,days,mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}