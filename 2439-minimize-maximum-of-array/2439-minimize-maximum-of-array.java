class Solution {
    public int minimizeArrayValue(int[] nums) {
        int n=nums.length;
        long sum=0;
        long ans=0;
        for(int i=0;i<n;i++)
        {
            sum+=nums[i];
            long avg=(int)((sum+i)/(i+1));
            ans=Math.max(ans,avg);
        }
        return (int)ans;
    }
}