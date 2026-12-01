class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int l = 0;
        int maxC = 0;
        int count = 0;
        boolean removed = false;
        for(int r=0;r<n;r++){
            if(nums[r] == 1){
                count++;
            }else{
                while(removed){
                    if(nums[l] == 0){
                        removed = false;
                    } else{
                        count--;
                    }
                    l++;
                }
                removed = true;
            }
            maxC = Math.max(maxC,count);
        }
        if(count == n) return n-1;
        else return maxC;
    }
}