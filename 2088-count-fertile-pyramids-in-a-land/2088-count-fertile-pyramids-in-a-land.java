class Solution {
    public int countPyramids(int[][] grid) {
        return count(reversed(grid)) + count(grid);
    }

    private int count(int[][] dp) {
        int m = dp.length;
        int n = dp[0].length;
        int totalPyramids = 0;
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (dp[i][j] == 1) {
                    dp[i][j] = Math.min(dp[i + 1][j - 1], 
                               Math.min(dp[i + 1][j], dp[i + 1][j + 1])) + 1;
                    totalPyramids += dp[i][j] - 1;
                }
            }
        }
        return totalPyramids;
    }

    private int[][] reversed(int[][] grid) {
        int m = grid.length;
        int[][] rev = new int[m][];
        for (int i = 0; i < m; i++) {
            rev[i] = grid[m - 1 - i].clone();
        }
        return rev;
    }
}
