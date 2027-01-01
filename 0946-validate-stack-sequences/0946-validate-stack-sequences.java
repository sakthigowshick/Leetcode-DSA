class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> st=new Stack<>();
        int n=pushed.length;
        int[] res=new int[n];
        int j=0;
        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && st.peek()==popped[j])
            {
                res[j++]=st.pop();
            }
            st.push(pushed[i]);
        }
        while(!st.isEmpty())
        {
            res[j++]=st.pop();
        }
        return Arrays.equals(popped,res);
    }
}