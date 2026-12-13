class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> st=new Stack<>();
        int l=0;
        int r=0;
        while(l<pushed.length && r<popped.length){
            st.push(pushed[l]);
            while(!st.isEmpty() && st.peek()==popped[r]){
                st.pop();
                r++;
            }
             l++;
            
            
        }
        while(r<popped.length){
            while(!st.isEmpty() && st.peek()==popped[r]){
                st.pop();
                
                
            }
            r++;
        }
        if(st.isEmpty()){
            return true;
        }
        return false;
    }
}