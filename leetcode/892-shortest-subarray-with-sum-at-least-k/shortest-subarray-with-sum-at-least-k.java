class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Deque<Integer> dq = new ArrayDeque<>();
        int minL = Integer.MAX_VALUE;

        for(int i=0;i<=n;i++){
            while(!dq.isEmpty() && prefix[i] - prefix[dq.peekFirst()] >= k){
                minL = Math.min(minL, i - dq.pollFirst());
            }
            while(!dq.isEmpty() && prefix[i] <= prefix[dq.peekLast()]){
                dq.pollLast();
            }
            dq.offerLast(i);
        }
        if(minL == Integer.MAX_VALUE) return -1;
        return minL;
    }
}