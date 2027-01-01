class Solution {
    public String sortVowels(String s) {
        char arr[]=s.toCharArray();
        int l=0;
        List<Character> ans=new ArrayList<>();
        int r=arr.length-1;
        List<Character>res=new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
                ans.add(ch);
            }
        }
        Collections.sort(ans);
        int index=0;
        for(int i=0;i<arr.length;i++){
            char ch=arr[i];
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U'){
                res.add(ans.get(index));
                index++;
            }else{
                res.add(arr[i]);
            }
        }
        StringBuilder sb=new StringBuilder();
        for(char ch:res){
            sb.append(ch);
        }
        return sb.toString();
    }
}