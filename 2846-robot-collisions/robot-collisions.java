class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n=positions.length;
        Integer index[]=new Integer[positions.length];
        for(int i=0;i<n;i++){
            index[i]=i;
        }
        Stack<Integer>st=new Stack<>();
        Arrays.sort(index,(a,b)->Integer.compare(positions[a],positions[b]));
        for(int i:index){
            // char ch=directions.charAt(i);
            if(directions.charAt(i)=='R'){
                st.push(i);
            }else{
               
                while(!st.isEmpty() && healths[i]>0){
                     int j=st.peek();
                    if(healths[i]>healths[j]){
                        healths[j]=0;
                        healths[i]--;
                        st.pop();
                    }else if(healths[i]==healths[j]){
                        healths[i]=0;
                        healths[j]=0;
                        st.pop();
                    }else if(healths[i]<healths[j]){
                        healths[i]=0;
                        healths[j]--;
                    }
                }
            }
        }
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<healths.length;i++){
            if(healths[i]>0){
                ans.add(healths[i]);
            }
        }
        return ans;
    }
}