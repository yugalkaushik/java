class Solution {
    public long continuousSubarrays(int[] nums) {
        Deque<Integer> maxI = new ArrayDeque<>();
        Deque<Integer> minI = new ArrayDeque<>();
        int n = nums.length;
        int l = 0;
        long maxL = 0;
        for(int r=0;r<n;r++){
            while(!maxI.isEmpty() && nums[maxI.peekLast()]<nums[r]){
                maxI.pollLast();
            }
            maxI.offerLast(r);

            while(!minI.isEmpty() && nums[minI.peekLast()]>nums[r]){
                minI.pollLast();
            }
            minI.offerLast(r);

            while(Math.abs(nums[maxI.peekFirst()] - nums[minI.peekFirst()]) > 2){
                if(maxI.peekFirst()==l) maxI.pollFirst();
                if(minI.peekFirst()==l) minI.pollFirst();
                l++;
            }

            maxL += r - l + 1;
        }
        return maxL; 
    }
}