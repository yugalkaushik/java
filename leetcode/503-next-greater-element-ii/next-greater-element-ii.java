class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] arr = new int[2*n];
        for(int i=0;i<arr.length;i++){
            arr[i] = nums[i%n];
        }
        int[] result = new int[n];
        Arrays.fill(result,-1);
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=2*n-1;i>=0;i--){
            while(!stack.isEmpty() && stack.peek() <= arr[i]){
                stack.pop();
            }
            if(i < n && !stack.isEmpty() && arr[i] < stack.peek()) result[i] = stack.peek();
            stack.push(arr[i]);
        }
        return result;
    }
}