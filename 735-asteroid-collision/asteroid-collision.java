class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<asteroids.length;i++){
            int val=asteroids[i];
            boolean isdamaged=false;
            while(!st.isEmpty() && val<0 && st.peek()>0){
                if(st.peek()<-val){
                    st.pop();
                    // break;
                }else if(st.peek()==-val){
                    st.pop();
                    isdamaged=true;
                    break;
                }else {
                    isdamaged=true;
                    break;
                }
            }
            if(!isdamaged){
                st.push(val);
            }
        }
        int arr[]=new int[st.size()];
        int j=0;
        for(int i:st){
            arr[j]=i;
            j++;
        }
        return arr;
    }
}