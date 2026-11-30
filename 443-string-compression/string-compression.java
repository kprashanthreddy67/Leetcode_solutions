class Solution {
    public int compress(char[] chars) {
        int index=0;
        int i=0;
        while(i<chars.length){
            char curr=chars[i];
            int cnt=0;
            while(i<chars.length && curr==chars[i]){
                cnt++;
                i++;
            }
            chars[index]=curr;
            index++;
            if(cnt>1){
                String key=String.valueOf(cnt);
                for(int j=0;j<key.length();j++){
                    chars[index]=key.charAt(j);
                    index++;
                }
            }
        }
        return index;
    }
}