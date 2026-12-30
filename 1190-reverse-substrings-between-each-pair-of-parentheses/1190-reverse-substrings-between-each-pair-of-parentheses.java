class Solution {
    public String reverseParentheses(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch:s.toCharArray())
        {
            if(!st.isEmpty() && ch==')')
            {
                char p=st.pop();
                String res="";
                while(p!='(')
                {
                    res+=p;
                    p=st.pop();
                }
                for(char ch1:res.toCharArray())
                {
                    st.push(ch1);
                }
            }
            else
            {
                st.push(ch);
            }
            
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty())
        {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}