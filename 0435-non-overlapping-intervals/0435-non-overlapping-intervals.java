class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        //sort 
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[1],b[1]));
        int l = intervals.length;
        int end = intervals[0][1];
        int ans =0;
        for(int i=1;i<l;i++){
            int sc = intervals[i][0];
            int ec = intervals[i][1];
            if(sc<end){
                ans++;
                end = Math.min(end, ec);
            }
            else{
                end = ec;
            }

        }
        return ans;
    }
}
