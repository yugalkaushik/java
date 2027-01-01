class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        ArrayList<int[]> result = new ArrayList<>();
        int n = intervals.length;
        int i = 0;
        while(i < n){
            if(intervals[i][1] < newInterval[0]){
                result.add(intervals[i]);
            }
            else if(intervals[i][0] <= newInterval[1]){
                newInterval[0] = Math.min(newInterval[0],intervals[i][0]);
                newInterval[1] = Math.max(newInterval[1],intervals[i][1]);
            }
            else{
                result.add(newInterval);
                newInterval = intervals[i];
            }
            i++;
        }
        result.add(newInterval);
        return result.toArray(new int[result.size()][]);
    }
}