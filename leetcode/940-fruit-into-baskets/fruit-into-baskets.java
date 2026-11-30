class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        int count = 0;
        int l = 0;
        int maxC = 0;
        for(int r=0;r<n;r++){
            while(!map.containsKey(fruits[r]) && map.size() == 2){
                maxC = Math.max(maxC,count);
                map.put(fruits[l],map.getOrDefault(fruits[l],0) - 1);
                count--;
                if(map.get(fruits[l]) == 0) map.remove(fruits[l]);
                l++;
            }
            map.put(fruits[r],map.getOrDefault(fruits[r],0) + 1);
            count++;
        }
        maxC = Math.max(maxC,count);
        return maxC;
    }
}