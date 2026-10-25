class Solution {
    public int closedIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        int[] directions = { -1, 0, 1, 0, -1 };
        int answer = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] != 0 || visited[r][c]) {
                    continue;
                }

                ArrayDeque<Integer> queue = new ArrayDeque<>();
                queue.offer(r * n + c);
                visited[r][c] = true;
                boolean closed = true;

                while (!queue.isEmpty()) {
                    int id = queue.poll();
                    int row = id / n;
                    int col = id % n;

                    if (row == 0 || row == m - 1 ||
                            col == 0 || col == n - 1) {
                        closed = false;
                    }

                    for (int d = 0; d < 4; d++) {
                        int nr = row + directions[d];
                        int nc = col + directions[d + 1];

                        if (nr >= 0 && nr < m && nc >= 0 && nc < n &&
                                grid[nr][nc] == 0 && !visited[nr][nc]) {
                            visited[nr][nc] = true;
                            queue.offer(nr * n + nc);
                        }
                    }
                }

                if (closed) {
                    answer++;
                }
            }
        }

        return answer;
    }
}