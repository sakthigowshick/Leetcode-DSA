class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch:s.toCharArray())
        {
            if(!st.isEmpty() && ch==')')
            {
                if(st.peek()=='(')
                {
                    st.pop();
                }
                else
                {
                    st.push(ch);
                }
            }
            else
            {
                st.push(ch);
            }
        }
        int c=0;
        while(!st.isEmpty())
        {
            c++;
            st.pop();
        }
        return c;
    }
}