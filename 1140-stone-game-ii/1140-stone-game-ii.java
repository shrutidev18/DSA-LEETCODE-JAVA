class Solution {
    private int[] suffixSum;
    private int[][] dp;
    private int n;

    public int stoneGameII(int[] piles) {
        n = piles.length;
        suffixSum = new int[n];
        dp = new int[n][n + 1];
        suffixSum[n - 1] = piles[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffixSum[i] = suffixSum[i + 1] + piles[i];
        }
        return dfs(0, 1);
    }

    private int dfs(int i, int M) {
        if (i + 2 * M >= n) {
            return suffixSum[i];
        }
        if (dp[i][M] != 0) {
            return dp[i][M];
        }

        int minOpponentStones = Integer.MAX_VALUE;
        for (int X = 1; X <= 2 * M; X++) {
            minOpponentStones = Math.min(minOpponentStones, dfs(i + X, Math.max(M, X)));
        }
        dp[i][M] = suffixSum[i] - minOpponentStones;
        return dp[i][M];
    }
}
