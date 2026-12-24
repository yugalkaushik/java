class Solution {
    public int maxWidthRamp(int[] nums) {
        int max = Integer.MIN_VALUE;
        int n = nums.length;
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(stack.isEmpty() || nums[i] < nums[stack.peek()]){
                stack.push(i);
            }
        }
        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && nums[i] >= nums[stack.peek()]){
                max = Math.max(max,i - stack.pop());
            }
        }
        if(max == Integer.MIN_VALUE) return 0;
        return max;
    }
}