class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Integer> st=new Stack<>();
        boolean[] invalid=new boolean[s.length()];
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='(')
            {
                st.push(i);
            }
            else if(ch==')')
            {
                if(!st.isEmpty())
                {
                    st.pop();
                }
                else
                {
                    invalid[i]=true;
                }
            }
        }
        while(!st.isEmpty())
        {
            invalid[st.pop()]=true;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            if(!invalid[i])
            {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}