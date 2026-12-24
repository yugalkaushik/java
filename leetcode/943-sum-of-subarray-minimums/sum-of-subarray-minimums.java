class Solution {
    public int sumSubarrayMins(int[] arr) {
        int MOD = 1_000_000_007;
        int n = arr.length;
        int[] NSE = new int[n];
        int[] PSE = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                PSE[i] = -1;
            } else {
                PSE[i] = stack.peek();
            }
            stack.push(i);
        }
        stack.clear();
        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && arr[stack.peek()] > arr[i]){
                stack.pop();
            }
            if(stack.isEmpty()){
                NSE[i] = n;
            } else {
                NSE[i] = stack.peek();
            }
            stack.push(i);
        }
        long sum = 0;
        for(int i=0;i<n;i++){
            long left = i - PSE[i];
            long right = NSE[i] - i;
            sum = (sum + (long)arr[i] * left * right) % MOD;
        }
        return (int)sum;
    }
}