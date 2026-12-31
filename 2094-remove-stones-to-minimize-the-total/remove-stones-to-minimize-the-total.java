class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<piles.length;i++){
            pq.add(piles[i]);
        }
        while(!pq.isEmpty() && k>0){
            int ans=pq.poll();
            int res=ans/2;
            
            pq.add(ans-res);
            k--;
        }
        int cal=0;
        for(int i:pq){
            cal+=i;
        }
        return cal;
    }
}