class Solution {
    public String findLongestWord(String s, List<String> dictionary) {
        String temp="";
        for(String word:dictionary){
            int l=0;
            int r=0;
            while(l<s.length() && r<word.length()){
                if(s.charAt(l)==word.charAt(r)){
                    l++;
                    r++;
                }else{
                    l++;
                }
            }
            if(r==word.length()){
                if(word.length()>temp.length()){
                    temp=word;
                }else if(word.length()==temp.length() && word.compareTo(temp)<0){
                    temp=word;
                }
            }
        }
        return temp;
    }
}