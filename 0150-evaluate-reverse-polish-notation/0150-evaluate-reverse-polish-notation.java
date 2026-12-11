class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        int a,b;
        for(var ch:tokens)
        {
            if(ch.equals("+"))
            {
                a=st.pop();
                b=st.pop();
                st.push(a+b);
            }
            else if(ch.equals("-"))
            {
                a=st.pop();
                b=st.pop();
                st.push(b-a);
            }
            else if(ch.equals("*"))
            {
                a=st.pop();
                b=st.pop();
                st.push(a*b);
            }
            else if(ch.equals("/"))
            {
                a=st.pop();
                b=st.pop();
                st.push(b/a);
            }
            else
            {
                st.push(Integer.parseInt(ch));
            }
            
        }
        return st.pop();
    }
}