class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int zeroes = 0;
        int l = 0;
        int maxC = 0;

        for(int r = 0; r < n; r++){
            if(nums[r] == 0) zeroes++;

            while(zeroes > k){
                if(nums[l] == 0) zeroes--;
                l++;
            }

            maxC = Math.max(maxC, r - l + 1);
        }

        return maxC;
    }
}