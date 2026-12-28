class Solution {
    public boolean ispossible(int[] piles,int h,int mid){
        int cnt=0;
        for(int i=0;i<piles.length;i++){
            int temp=piles[i]/mid;
            if(piles[i]%mid!=0){
                temp++;
            }
            h-=temp;
            
        }
             if(h>=0){
                return true;
            }
        return false;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int l=1;
        int r=(int)Math.pow(10,9);
        while(l<=r){
            int mid=l+(r-l)/2;
            if(ispossible(piles,h,mid)){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return l;
    }
}