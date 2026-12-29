class Solution {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int left=0;
        int right=1;

        while(right<=n-1){
            if(nums[left]==nums[right]){
                return true;
            }
            else{ left++;
            right++;
            }
        }
        return false;
    }
}