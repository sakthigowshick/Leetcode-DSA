class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[n];
        Arrays.fill(ans,-1);
        for(int i=0;i<2*n;i++)
        {
            int index=i%n;
            while(!st.isEmpty() && nums[index]>nums[st.peek()])
            {
                int prev=st.pop();
                ans[prev]=nums[index];
            }
            if(i<n)
            {
                st.push(index);
            }
        }
        return ans;
    }
}