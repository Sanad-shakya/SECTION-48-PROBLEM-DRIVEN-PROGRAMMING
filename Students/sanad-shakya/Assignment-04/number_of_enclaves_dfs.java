
class Solution {

    public int numEnclaves(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        // Traverse boundary rows

        for (int j = 0; j < m; j++) {

            dfs(grid, 0, j);
            dfs(grid, n - 1, j);
        }

        // Traverse boundary columns

        for (int i = 0; i < n; i++) {

            dfs(grid, i, 0);
            dfs(grid, i, m - 1);
        }

        // Count remaining land cells

        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1) {
                    count++;
                }
            }
        }

        return count;
    }

    public void dfs(int[][] grid, int i, int j) {

        int n = grid.length;
        int m = grid[0].length;

        if (i < 0 || j < 0 ||
            i >= n || j >= m ||
            grid[i][j] == 0) {

            return;
        }

        // Mark visited

        grid[i][j] = 0;

        // Visit four directions

        dfs(grid, i - 1, j);
        dfs(grid, i + 1, j);
        dfs(grid, i, j - 1);
        dfs(grid, i, j + 1);
    }
}
