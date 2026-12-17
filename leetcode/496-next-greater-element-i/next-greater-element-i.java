class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums1.length;i++){
            map.put(nums1[i],i);
        }
        int[] result = new int[nums1.length];
        Arrays.fill(result,-1);
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i=nums2.length-1;i>=0;i--){
            while(!stack.isEmpty() && nums2[i] > stack.peek()){
                stack.pop();
            }
            if(map.containsKey(nums2[i]) && !stack.isEmpty() && stack.peek() > nums2[i]){
                result[map.get(nums2[i])] = stack.peek();
            }
            stack.push(nums2[i]);
        }
        return result;
    }
}