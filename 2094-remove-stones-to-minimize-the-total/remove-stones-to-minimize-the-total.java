class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<piles.length;i++){
            pq.add(piles[i]);
        }
        while(!pq.isEmpty() && k>0){
            int top=pq.poll();
            int ans=top/2;
            pq.add(top-ans);
            k--;
        }
        int res=0;
        for(int i:pq){
            res+=i;

        }
        return res;
    }
}