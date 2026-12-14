class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int totalPyramids = 0;

        // 1. Count regular pyramids (bottom-up DP)
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }

        for (int r = m - 2; r >= 0; r--) {
            for (int c = 1; c < n - 1; c++) {
                if (dp[r][c] == 1) {
                    dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], 
                                   Math.min(dp[r + 1][c], dp[r + 1][c + 1]));
                    totalPyramids += dp[r][c] - 1;
                }
            }
        }

        // 2. Count inverse pyramids (top-down DP)
        for (int i = 0; i < m; i++) {
            dp[i] = grid[i].clone();
        }

        for (int r = 1; r < m; r++) {
            for (int c = 1; c < n - 1; c++) {
                if (dp[r][c] == 1) {
                    dp[r][c] = 1 + Math.min(dp[r - 1][c - 1], 
                                   Math.min(dp[r - 1][c], dp[r - 1][c + 1]));
                    totalPyramids += dp[r][c] - 1;
                }
            }
        }

        return totalPyramids;
    }
}
