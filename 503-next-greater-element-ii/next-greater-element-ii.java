class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        int arr[]=new int[nums.length];
        for(int i=(n*2)-1;i>=0;i--){
            int val=nums[i%n];
            while(!st.isEmpty() && val>=st.peek()){
                st.pop();
            }

            if(i<n){
                if(!st.isEmpty()){
                    arr[i%n]=st.peek();
                }else{
                    arr[i%n]=-1;
                }
            }
            st.push(val);
        }
        return arr;
    }
}