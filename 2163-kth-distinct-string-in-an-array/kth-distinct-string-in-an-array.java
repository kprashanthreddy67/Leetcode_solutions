class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> hm=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }
        List<String> ans=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            if(hm.get(arr[i])==1){
                ans.add(arr[i]);    
            }
        }
        for(int i=0;i<ans.size();i++){
            k--;
            if(k==0){
                return ans.get(i);
            }
        }
        return "";
    }
}