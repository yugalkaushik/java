class Solution {
    public int minOperations(int[] nums, int x) {
        int n = nums.length;
        int l = 0;
        int maxL = -1;
        int sum = 0;
        int total = 0;

        for(int num : nums) total += num;

        int target = total - x;

        for(int r = 0; r < n; r++) {
            sum += nums[r];

            while(l <= r && sum > target) {
                sum -= nums[l];
                l++;
            }

            if(sum == target) {
                maxL = Math.max(maxL, r - l + 1);
            }
        }

        if(maxL == -1) return -1;
        return n - maxL;
    }
}