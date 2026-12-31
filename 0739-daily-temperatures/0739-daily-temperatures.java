class Solution {
    public int[] dailyTemperatures(int[] a) {
        Stack<Integer> st=new Stack<>();
        int n=a.length;
        st.push(n-1);
        int[] ans=new int[n];
        for(int i=n-2;i>=0;i--)
        {
            while(!st.isEmpty())
            {
                int top=st.peek();
                if(a[i]>=a[top])
                {
                   st.pop();
                }
                else
                {
                    ans[i]=top-i;
                    break;
                 }
            }
            st.push(i);
        }
        return ans;
    }
}