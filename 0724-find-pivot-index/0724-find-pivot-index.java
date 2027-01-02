class Solution {
    public int pivotIndex(int[] nums) {
        int[] prefix= new int[nums.length+1];
        int[] suffix= new int[nums.length+1];
        int n=nums.length;
        for(int i=0;i<nums.length;i++){
            prefix[i+1]=prefix[i]+nums[i];
        }
         for(int i=n-1; i>=0; i--){
            suffix[i] = suffix[i+1] + nums[i];
        }
        for(int i=0; i<n; i++){
            if(prefix[i] == suffix[i+1]){
                return i;
            }
        }
        return -1;
    }
}