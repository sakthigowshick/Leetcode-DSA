class Solution {
    public int minSwaps(int[] nums) {
        int n=nums.length;
        int c=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]==1)
            {
                c++;
            }
        }
        if(c==0 || c==n) return 0;
        int co=0;
        for(int i=0;i<c;i++)
        {
            if(nums[i]==1)
            {
                co++;
            }
        }
        int max=co;
        for(int i=1;i<n;i++)
        {
            if(nums[(i-1)%n]==1)
            {
                co--;
            }
            if(nums[(i+c-1)%n]==1)
            {
                co++;
            }
            max=Math.max(max,co);
        }
        return c-max;
    }
}