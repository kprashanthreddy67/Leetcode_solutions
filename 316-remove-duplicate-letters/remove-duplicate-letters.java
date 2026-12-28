class Solution {
    public String removeDuplicateLetters(String s) {
        int arr[]=new int[26];
        HashSet<Character> hs=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            arr[ch-'a']++;
        }
        Stack<Character> st =new Stack<>();
        int max=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            arr[ch-'a']--;
            if(hs.contains(ch)){
                continue;
            }
            while(!st.isEmpty() && arr[st.peek()-'a']>0 && ch<st.peek()){
                hs.remove(st.pop());
            }
            st.push(ch);
            hs.add(ch);
        }
        StringBuilder sb=new StringBuilder();
        for(char ch:st){
            sb.append(ch);
        }
        return sb.toString();
    }
}