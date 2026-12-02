class Solution {
    public int maxFrequency(int[] nums, int k) {
        long total = 0;
        int n = nums.length;
        int l = 0;
        int maxL = 0;
        Arrays.sort(nums);
        for(int r=0;r<n;r++){
            total += nums[r];
            while((long)nums[r] * (r - l + 1) > total + k){
                total -= nums[l];
                l++;
            }
            maxL = Math.max(maxL,r - l + 1);
        }
        return maxL;
    }
}