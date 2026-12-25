class Solution {
    public int evalRPN(String[] tokens) {
        int n = tokens.length;
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=0;i<n;i++){
            String c = tokens[i];
            if(c.equals("+")){
                int a = stack.pop();
                int b = stack.pop();
                stack.push(a+b);
                continue;
            }
            if(c.equals("-")){
                int a = stack.pop();
                int b = stack.pop();
                stack.push(b-a);
                continue;
            }
            if(c.equals("*")){
                int a = stack.pop();
                int b = stack.pop();
                stack.push(a*b);
                continue;
            }
            if(c.equals("/")){
                int a = stack.pop();
                int b = stack.pop();
                stack.push(b/a);
                continue;
            }
            int num = Integer.parseInt(c);
            stack.push(num);
        }
        return stack.pop();
    }
}