class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        long ans=0;
        int i=0;
        int j=costs.length-1;
        PriorityQueue<Integer> pq1=new PriorityQueue<>();
        PriorityQueue<Integer> pq2=new PriorityQueue<>();
        while(k>0){
            while(pq1.size()<candidates && i<=j){
                pq1.add(costs[i]);
                i++;
            }
            while(pq2.size()<candidates && j>=i){
                pq2.add(costs[j]);
                j--;
            }
            int minpq1=(!pq1.isEmpty()?pq1.peek():Integer.MAX_VALUE);
            int minpq2=(!pq2.isEmpty()?pq2.peek():Integer.MAX_VALUE);
            if(minpq1<=minpq2){
               if(!pq1.isEmpty()){
                ans+=pq1.poll();
               }
            }else{
                if(!pq2.isEmpty()){
                    ans+=pq2.poll();
                }
            }
            k--;
        }
        return ans;
    }
}