class Solution {
    public String decodeString(String s) {
        Stack<Character> st=new Stack<>();
         
        for(char ch:s.toCharArray())
        {
            if(!st.isEmpty() && ch==']')
            {
                char p=st.pop();
                StringBuilder sb=new StringBuilder();
                while(p!='[')
                {
                    sb.append(p);
                    p=st.pop();
                }
                String res=sb.reverse().toString();
                sb.setLength(0);
                int val=0;
                int base=1;
                while(!st.isEmpty() && Character.isDigit(st.peek()))
                {
                    val+=(st.pop()-'0')*base;
                    base*=10;
                }
                String res1="";
                while(val!=0)
                {
                    res1+=res;
                    val--;
                }
                for(char ch1:res1.toCharArray())
                {
                    st.push(ch1);
                }
            }
            else
            {
                st.push(ch);
            }
        }
        StringBuilder sb1=new StringBuilder();
        while(!st.isEmpty())
        {
            sb1.append(st.pop());
        }
        return sb1.reverse().toString();
    }
}