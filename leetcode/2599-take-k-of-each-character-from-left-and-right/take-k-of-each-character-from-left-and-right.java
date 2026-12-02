class Solution {
    public int takeCharacters(String s, int k) {
        int n = s.length();
        HashMap<Character,Integer> total = new HashMap<>();
        for(char c:s.toCharArray()){
            total.put(c,total.getOrDefault(c,0)+1);
        }
        for(char c : new char[]{'a', 'b', 'c'}){
            if(total.getOrDefault(c, 0) < k) return -1;
        }
        HashMap<Character,Integer> curr = new HashMap<>();
        int l = 0;
        int maxL = 0;
        for(int r=0;r<n;r++){
            char c = s.charAt(r);
            curr.put(c,curr.getOrDefault(c,0)+1);

            while(total.get(c) - curr.get(c) < k){
                curr.put(s.charAt(l),curr.get(s.charAt(l)) - 1);
                l++;
            }

            maxL = Math.max(maxL,r - l + 1);
        }
        return n - maxL;
    }
}