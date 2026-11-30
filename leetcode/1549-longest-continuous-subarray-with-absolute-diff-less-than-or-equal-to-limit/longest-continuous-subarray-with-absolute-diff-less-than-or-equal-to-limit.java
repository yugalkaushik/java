class Solution {
    public int longestSubarray(int[] nums, int limit) {
        int n = nums.length;
        int maxC = 0;
        int l = 0;

        Deque<Integer> maxD = new ArrayDeque<>();
        Deque<Integer> minD = new ArrayDeque<>();

        for(int r=0;r<n;r++){
            while(!minD.isEmpty() && nums[minD.peekLast()] > nums[r]){
                minD.pollLast();
            }
            minD.offerLast(r);
            while(!maxD.isEmpty() && nums[maxD.peekLast()] < nums[r]){
                maxD.pollLast();
            }
            maxD.offerLast(r);
            while(nums[maxD.peekFirst()] - nums[minD.peekFirst()] > limit){
                if(maxD.peekFirst() == l) maxD.pollFirst();
                if(minD.peekFirst() == l) minD.pollFirst();
                l++;
            }
            maxC = Math.max(maxC, r - l + 1);
        }
        return maxC;
    }
}