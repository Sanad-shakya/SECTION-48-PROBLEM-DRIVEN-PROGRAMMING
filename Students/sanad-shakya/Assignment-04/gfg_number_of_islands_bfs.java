
import java.util.*;

class Solution {

    public int countIslands(char[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        boolean[][] visited = new boolean[n][m];

        int count = 0;

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == '1' && !visited[i][j]) {

                    count++;

                    Queue<int[]> q = new LinkedList<>();

                    q.add(new int[]{i, j});
                    visited[i][j] = true;

                    while (!q.isEmpty()) {

                        int[] current = q.poll();

                        int x = current[0];
                        int y = current[1];

                        for (int k = 0; k < 8; k++) {

                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if (nx >= 0 && ny >= 0 &&
                                nx < n && ny < m &&
                                grid[nx][ny] == '1' &&
                                !visited[nx][ny]) {

                                visited[nx][ny] = true;
                                q.add(new int[]{nx, ny});
                            }
                        }
                    }
                }
            }
        }

        return count;
    }
}
