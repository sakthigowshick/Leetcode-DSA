class Solution {
    public List<String> summaryRanges(int[] nums) {
        int n = nums.length;
        List<String> ans = new ArrayList<>();
        int j = 0;
        if (nums.length == 0)
            return ans;
        int s = nums[0];
        int e = nums[0];
        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                e=nums[i];
            } else {
                if (s == e) {
                    String str = String.valueOf(s);
                    ans.add(str);
                } else {
                    String str = s + "->" + e;
                    ans.add(str);
                }
                s = nums[i];
                e = nums[i];

            }
        }
        if (s == e) {
            String str = String.valueOf(s);
            ans.add(str);
        } else {
            String str = s + "->" + e;
            ans.add(str);
        }
        return ans;
    }
}