class Solution {
    public int[] canSeePersonsCount(int[] h) {
        int n = h.length;
        int[] res = new int[n];
        Stack<Integer> st = new Stack<>();
        // st.push(n-1);
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && h[st.peek()]<h[i]){
                  res[i]+=1;
                st.pop();
              

            }
            if(!st.isEmpty()){
                res[i]+=1;
                
            }
            st.push(i);
            
        }
        return res;
    }
}