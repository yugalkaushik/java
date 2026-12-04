class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> maxD = new ArrayDeque<>();
        int[] result = new int[n-k+1];
        int l = 0;
        for(int r=0;r<n;r++){
            while(!maxD.isEmpty() && nums[maxD.peekLast()] < nums[r]){
                maxD.pollLast();
            }
            maxD.offerLast(r);
            if(r>=k-1){
                result[l] = nums[maxD.peekFirst()];
                if(maxD.peekFirst() == l){
                    maxD.pollFirst();
                }
                l++;
            }
        }
        return result;
    }
}