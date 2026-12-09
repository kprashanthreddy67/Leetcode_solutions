class Solution {
    public String smallestSubsequence(String s) {
        HashSet<Character> hs=new HashSet<>();
        int freq[]=new int[26];
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']++;
        }
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'a']--;
            if(hs.contains(ch)){
                continue;
            }
            while(!st.isEmpty() && st.peek()>ch &&  freq[st.peek()-'a']>0){
                hs.remove(st.pop());
            }
            hs.add(ch);
            st.push(ch);
            
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}