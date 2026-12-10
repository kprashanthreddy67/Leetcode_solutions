class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st=new Stack<>();
    
        int arr[]=new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            int val=temperatures[i];
            while(!st.isEmpty() && val>temperatures[st.peek()]){
                int k=st.pop();
                int res=i-k;
                arr[k]=res;
                // j++;
            }
             st.push(i);
            
        }
        return arr;
    }
}