class Solution {
    public long totalCost(int[] costs, int k, int candidates) {
        long ans=0;
        int i=0;
        PriorityQueue<Integer> p1=new PriorityQueue<>();
        PriorityQueue<Integer> p2=new PriorityQueue<>();
        int j=costs.length-1;
        while(k>0){
            while(p1.size()<candidates && i<=j){
                p1.add(costs[i]);
                i++;
            }
            while(p2.size()<candidates && j>=i){
                p2.add(costs[j]);
                    j--;
                
            }
            int minp1=(!p1.isEmpty()?p1.peek():Integer.MAX_VALUE);
            int minp2=(!p2.isEmpty()?p2.peek():Integer.MAX_VALUE);
            if(minp1<=minp2){
                if(!p1.isEmpty()){
                    ans+=p1.poll();
                }
            }else{
                if(!p2.isEmpty()){
                    ans+=p2.poll();
                }
            }
            k--;
        }
        return ans;
    }
}