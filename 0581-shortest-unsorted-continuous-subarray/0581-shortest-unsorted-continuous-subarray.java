class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int[] ans=nums.clone();
        Arrays.sort(nums);
        int l=0,r=nums.length-1;
        while(l!=nums.length && nums[l]==ans[l])
        {
            l++;
        }
        while(r>=0 && nums[r]==ans[r])
        {
            r--;
        }
        if(l>r)
        {
            return 0;
        }
        return r-l+1;

    }
}