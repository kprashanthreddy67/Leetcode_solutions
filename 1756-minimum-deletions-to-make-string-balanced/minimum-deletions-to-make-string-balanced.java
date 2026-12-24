class Solution {
    public int minimumDeletions(String s) {
        int left_b[]=new int[s.length()];
        int right_a[]=new int[s.length()];
        int left=0;
        int right=0;
        int min=Integer.MAX_VALUE;
        left_b[0]=0;
        for(int i=1;i<s.length();i++){
            left_b[i]=left_b[i-1];
            if(s.charAt(i-1)=='b'){
                left_b[i]++;
            }
        }
        right_a[right_a.length-1]=0;
        for(int i=s.length()-2;i>=0;i--){
            right_a[i]=right_a[i+1];
            if(s.charAt(i+1)=='a'){
                right_a[i]++;
            }
        }
        
        for(int i=0;i<left_b.length;i++){
            min=Math.min(min,left_b[i]+right_a[i]);
        }
        return min;
        // Stack<Character> st=new Stack<>();
        // int cnt=0;
        // for(int i=0;i<s.length();i++){
        //     char ch=s.charAt(i);
        //     if(!st.isEmpty() && ch=='a' && st.peek()=='b'){
        //         st.pop();
        //         cnt++;
        //     }else{
        //         st.push(ch);
        //     }
        // }
        // return cnt;
    }
}