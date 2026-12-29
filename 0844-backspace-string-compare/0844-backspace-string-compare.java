class Solution {
    public boolean backspaceCompare(String s, String t) {
        return build(s).equals(build(t));
    }
    public static Stack<Character> build(String s)
    {
        Stack<Character> st=new Stack<>();
        for(char ch:s.toCharArray())
        {
            if(ch!='#')
            {
                st.push(ch);
            }
            else if(!st.isEmpty())
            {
                st.pop();
            }
        }
        return st;
    }
}