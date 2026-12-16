class Solution {
    public int minSwaps(String s) {
        int n = s.length();
        int count = 0;
        Deque<Character> stack = new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(s.charAt(i) == ']'){
                if(stack.isEmpty()){
                    count++;
                } else {
                    stack.pop();
                }
            }
            if(s.charAt(i) == '['){
                stack.push('[');
            }
        }
        return Math.ceilDiv(count,2);
    }
}