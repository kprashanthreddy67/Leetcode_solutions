class Solution {
    public int[] topKFrequent(int[] nums, int k) {
          HashMap<Integer,Integer> hm=new HashMap<>();
          for(int i=0;i<nums.length;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
          }
          List<Integer> ans=new ArrayList<>(hm.keySet());
          Collections.sort(ans,(a,b)->hm.get(b)-hm.get(a));
          int arr[]=new int[k];
          for(int i=0;i<k;i++){
            arr[i]=ans.get(i);

          }
          return arr;
    }
}