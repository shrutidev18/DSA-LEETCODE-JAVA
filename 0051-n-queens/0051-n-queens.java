class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] grid = new char[n][n];
        for (char[] line : grid) Arrays.fill(line, '.');
        
        search(0, n, grid, new boolean[n], new boolean[2 * n], new boolean[2 * n], res);
        return res;
    }

    private void search(int r, int n, char[][] grid, boolean[] cols, boolean[] d1, boolean[] d2, List<List<String>> res) {
        if (r == n) {
            List<String> valid = new ArrayList<>();
            for (char[] line : grid) valid.add(new String(line));
            res.add(valid);
            return;
        }
        for (int c = 0; c < n; c++) {
            int id1 = r - c + n, id2 = r + c;
            if (cols[c] || d1[id1] || d2[id2]) continue;
            
            grid[r][c] = 'Q';
            cols[c] = d1[id1] = d2[id2] = true;
            search(r + 1, n, grid, cols, d1, d2, res);
            cols[c] = d1[id1] = d2[id2] = false;
            grid[r][c] = '.';
        }
    }
}
