class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        StringBuilder sb=new StringBuilder();
        ArrayList<Character> ans=new ArrayList<>(hm.keySet());
        Collections.sort(ans,(a,b)->hm.get(b)-hm.get(a));
        for(char ch:ans){
            int time=hm.get(ch);
            for(int j=0;j<time;j++){
                sb.append(ch);
            }
        }
        return sb.toString();

    }
}