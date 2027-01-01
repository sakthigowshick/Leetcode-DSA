class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(var a:asteroids)
        {
            while(!st.isEmpty() && st.peek()>0 && a<0)
            {
                if(st.peek()<-a)
                {
                    st.pop();
                    continue;
                }
                if(st.peek()==-a)
                {
                    st.pop();
                }
                a=0;
            }
            if(a!=0)
            {
                st.push(a);
            }
        }
        int[] res=new int[st.size()];
        int i=st.size()-1;
        while(!st.isEmpty())
        {
            res[i--]=st.pop();
        }
        return res;
    }
}