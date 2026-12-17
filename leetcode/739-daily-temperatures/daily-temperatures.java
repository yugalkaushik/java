class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        Arrays.fill(result,0);
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && temperatures[i] >= temperatures[stack.peek()]){
                stack.pop();
            }
            if(!stack.isEmpty() && temperatures[i] < temperatures[stack.peek()]){
                result[i] = stack.peek() - i;
            }
            stack.push(i);
        }
        return result;
    }
}