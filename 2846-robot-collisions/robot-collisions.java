class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n=positions.length;
        Integer[] index=new Integer[n];
        for(int i=0;i<n;i++){
            index[i]=i;
        }
        Arrays.sort(index,(a,b)->Integer.compare(positions[a],positions[b]));
        Stack<Integer>st=new Stack<>();
        for(int i:index){
            if(directions.charAt(i)=='R'){
                st.push(i);
            }else{
                while(!st.isEmpty() && healths[i]>0){
                    int j=st.peek();
                    if(healths[i]>healths[j]){
                        healths[i]--;
                        healths[j]=0;
                        st.pop();
                    }else if(healths[i]<healths[j]){
                        healths[j]--;
                        healths[i]=0;
                    }else if(healths[i]==healths[j]){
                        healths[i]=0;
                        healths[j]=0;
                        st.pop();
                    }
                }
            }
        }
        List<Integer> ans=new  ArrayList<>();
        for(int i=0;i<n;i++){
            if(healths[i]>0){
                ans.add(healths[i]);
            }
        }
        return ans;
        
    }
}