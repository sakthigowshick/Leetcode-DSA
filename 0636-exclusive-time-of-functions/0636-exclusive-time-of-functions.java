class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        Stack<Integer> st=new Stack<>();
        int prev=0;
        int[] ans=new int[n];
        for(String log:logs)
        {
            String[] s=log.split(":");
            int id=Integer.parseInt(s[0]);
            String type=s[1];
            int time=Integer.parseInt(s[2]);
            if(type.equals("start"))
            {
                if(!st.isEmpty())
                {
                    ans[st.peek()]+=time-prev;
                }
                st.push(id);
                prev=time;
            }
            else
            {
                ans[st.pop()]+=time-prev+1;
                prev=time+1;
            }
        }
        return ans;
    }
}