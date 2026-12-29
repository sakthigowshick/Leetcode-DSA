class Solution {
    public String removeDuplicates(String s, int k) {
         
        Stack<Character> st=new Stack<>();
        Stack<Integer> count=new Stack<>();
        int c=k;
        for(char ch:s.toCharArray())
        {
             if(!st.isEmpty() && st.peek()==ch)
             {
                count.push(count.pop()+1);
             }
             else
             {
                count.push(1);
             }
             st.push(ch);
             if(count.peek()==k)
             {
                count.pop();
                while(k!=0)
                {
                    st.pop();
                    k--;
                }
                k=c;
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