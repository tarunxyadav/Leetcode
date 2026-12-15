
import java.util.*;

class Solution {
    int minR, minC, maxR, maxC;
    int m, n;

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;

        List<int[]> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    minR = maxR = i;
                    minC = maxC = j;

                    dfs(land, i, j);

                    list.add(new int[]{
                        minR, minC, maxR, maxC
                    });
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }

    void dfs(int[][] land, int r, int c) {
        if (r < 0 || c < 0 || r >= m || c >= n ||
            land[r][c] == 0) {
            return;
        }

        land[r][c] = 0;

        minR = Math.min(minR, r);
        minC = Math.min(minC, c);
        maxR = Math.max(maxR, r);
        maxC = Math.max(maxC, c);

        dfs(land, r + 1, c);
        dfs(land, r - 1, c);
        dfs(land, r, c + 1);
        dfs(land, r, c - 1);
    }
}
