class Solution {
    public int[][] findFarmland(int[][] grid) {
        List<int[]> plots = new ArrayList<>();
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1 && (r == 0 || grid[r - 1][c] == 0) && (c == 0 || grid[r][c - 1] == 0)) {
                    int endR = r, endC = c;
                    while (endR + 1 < grid.length && grid[endR + 1][c] == 1) endR++;
                    while (endC + 1 < grid[0].length && grid[r][endC + 1] == 1) endC++;
                    plots.add(new int[]{r, c, endR, endC});
                }
            }
        }
        return plots.toArray(new int[0][]);
    }
}
