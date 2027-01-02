class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        ArrayList<int[]> result = new ArrayList<>();
        int p1 = 0;
        int p2 = 0;
        int m = firstList.length;
        int n = secondList.length;
        while(p1 < m && p2 < n){
            int a = Math.min(firstList[p1][1],secondList[p2][1]);
            int b = Math.max(firstList[p1][0],secondList[p2][0]);
            if(b <= a){
                result.add(new int[]{b,a});
            }
            if(firstList[p1][1] < secondList[p2][1]){
                p1++;
            }else{
                p2++;
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}