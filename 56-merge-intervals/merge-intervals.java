class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
        List<int[]> ans=new ArrayList<>();
        int start=intervals[0][0];
        int end=intervals[0][1];
        for(int res[]:intervals){
            int st=res[0];
            int en=res[1];
            if(end>=st){
                start=Math.min(start,st);
                end=Math.max(end,en);
            }else{
                ans.add(new int[]{start,end});
                start=st;
                end=en;
            }
        }
        ans.add(new int[]{start,end});
        int temp[][]=new int[ans.size()][2];
        for(int i=0;i<ans.size();i++){
            temp[i]=ans.get(i);
        }
        return temp;
    }
}