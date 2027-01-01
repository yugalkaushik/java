class Solution {
    public int[][] merge(int[][] intervals) {
        ArrayList<int[]> result = new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        int i = 0;
        int j = 1;
        int n = intervals.length;
        while(i < n){
            int left = i;
            int right = i;
            while(j < n && intervals[right][1] >= intervals[j][0]){
                if(intervals[right][1] < intervals[j][1]){
                    right = j;
                }
                j++;
            }
            result.add(new int[]{intervals[left][0],intervals[right][1]});
            i = j;
            j = i+1;
        }
        return result.toArray(new int[result.size()][]);
    }
}