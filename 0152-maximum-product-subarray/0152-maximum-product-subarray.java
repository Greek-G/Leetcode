class Solution {
    public int maxProduct(int[] nums) {
        int ms = nums[0];
        int mins = nums[0];
        int res = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int v1=nums[i];
            int v2=mins*nums[i];
            int v3=ms*nums[i];

            ms=Math.max(v1, Math.max(v2, v3));
            mins=Math.min(v1, Math.min(v2, v3));

            res=Math.max(res, ms);
        }

        return res;
    }
}