class Solution {
    public int minNumberOperations(int[] target) {
        Queue<Integer> q=new LinkedList<>();
        int n=target.length;
        for(int i=0;i<n;i++)
        {
            q.offer(target[i]);
        }
        int ans=0;
        int curr=0;
        int prev=0;
        while(!q.isEmpty())
        {
            curr=q.poll();
            if(curr>prev)
            {
                ans=ans+(curr-prev);
               
            }
             System.out.println(prev);
            prev=curr;

        }
        return ans;

    }
}