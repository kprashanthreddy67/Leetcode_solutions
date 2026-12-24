class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans=new ArrayList<>();
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<p.length();i++){
            char ch=p.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int l=0;
        // int ans=0;
        HashMap<Character,Integer> hm2=new HashMap<>();
        for(int r=0;r<s.length();r++){
            char ch=s.charAt(r);
            hm2.put(ch,hm2.getOrDefault(ch,0)+1);
            while(r-l+1>p.length()){
                char ch1=s.charAt(l);
                hm2.put(ch1,hm2.get(ch1)-1);
                if(hm2.get(ch1)==0){
                    hm2.remove(ch1);
                }
                l++;
            }
            if(r-l+1==p.length()){
                if(hm.equals(hm2)){
                    ans.add(l);
                }
            }
            
        }
        return ans;
    }
}