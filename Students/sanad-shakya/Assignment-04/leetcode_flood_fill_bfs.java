
import java.util.*;

class Solution {

    public int[][] floodFill(int[][] image, int sr,
                             int sc, int color) {

        int oldColor = image[sr][sc];

        if (oldColor == color) {
            return image;
        }

        int n = image.length;
        int m = image[0].length;

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{sr, sc});

        image[sr][sc] = color;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!q.isEmpty()) {

            int[] current = q.poll();

            int x = current[0];
            int y = current[1];

            for (int k = 0; k < 4; k++) {

                int nx = x + dx[k];
                int ny = y + dy[k];

                if (nx >= 0 && ny >= 0 &&
                    nx < n && ny < m &&
                    image[nx][ny] == oldColor) {

                    image[nx][ny] = color;

                    q.add(new int[]{nx, ny});
                }
            }
        }

        return image;
    }
}
