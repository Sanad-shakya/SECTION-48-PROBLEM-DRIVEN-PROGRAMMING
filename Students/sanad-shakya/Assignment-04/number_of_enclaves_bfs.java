
import java.util.*;

class Solution {

    public int numEnclaves(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        // Add boundary land cells

        for (int i = 0; i < n; i++) {

            if (grid[i][0] == 1) {
                q.add(new int[]{i, 0});
                grid[i][0] = 0;
            }

            if (grid[i][m - 1] == 1) {
                q.add(new int[]{i, m - 1});
                grid[i][m - 1] = 0;
            }
        }

        for (int j = 0; j < m; j++) {

            if (grid[0][j] == 1) {
                q.add(new int[]{0, j});
                grid[0][j] = 0;
            }

            if (grid[n - 1][j] == 1) {
                q.add(new int[]{n - 1, j});
                grid[n - 1][j] = 0;
            }
        }

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        // BFS traversal

        while (!q.isEmpty()) {

            int[] current = q.poll();

            int x = current[0];
            int y = current[1];

            for (int k = 0; k < 4; k++) {

                int nx = x + dx[k];
                int ny = y + dy[k];

                if (nx >= 0 && ny >= 0 &&
                    nx < n && ny < m &&
                    grid[nx][ny] == 1) {

                    grid[nx][ny] = 0;

                    q.add(new int[]{nx, ny});
                }
            }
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
}
