class Solution {
    public int minRectanglesToCoverPoints(int[][] points, int w) {
        int n = points.length;
        int[] xs = new int[n];
        for (int i = 0; i < n; i++) {
            xs[i] = points[i][0];
        }
        Arrays.sort(xs);
        
        int rectangles = 0;
        long currentEnd = -1L;
        
        for (int x : xs) {
            if (x > currentEnd) {
                rectangles++;
                currentEnd = (long) x + w;
            }
        }
        
        return rectangles;
    }
}