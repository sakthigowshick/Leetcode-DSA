class Solution {
    public int[] twoSum(int[] n, int t) {
        int l=0;
        int r=n.length-1;
        while(l<r)
        {
            if(n[l]+n[r]==t)
            {
                return new int[]{l,r};
            }
            r--;
            if(l+1==r)
            {
                if(n[l]+n[r]==t)
                {
                   return new int[]{l,r};
                }
                l++;
                r=n.length-1;
            }
        }
        return new int[]{l,r};
    }
}