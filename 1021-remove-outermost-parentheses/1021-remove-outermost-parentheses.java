class Solution {
    public String removeOuterParentheses(String s) {
        Stack<Character> st=new Stack<>();
        String ans="";
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(ch =='(')
            {
                st.push(ch);
                int len=st.size();
                if(len>1)
                {
                    ans=ans+ch;
                }
            }
            else
            {
                int len=st.size();
                if(len>1)
                {
                    ans=ans+ch;
                }
                st.pop();
            }
        }
        return ans;
    }
}