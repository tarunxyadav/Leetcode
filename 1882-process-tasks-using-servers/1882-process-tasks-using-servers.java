import java.util.*;

class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = servers.length;
        int m = tasks.length;

        int[] ans = new int[m];

        // Available servers: smallest weight, then smallest index
        PriorityQueue<Integer> available = new PriorityQueue<>((a, b) -> {
            if (servers[a] != servers[b]) {
                return Integer.compare(servers[a], servers[b]);
            }
            return Integer.compare(a, b);
        });

        // Busy servers: earliest free time, then smallest weight, then index
        PriorityQueue<int[]> busy = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            if (servers[a[1]] != servers[b[1]]) {
                return Integer.compare(servers[a[1]], servers[b[1]]);
            }
            return Integer.compare(a[1], b[1]);
        });

        for (int i = 0; i < n; i++) {
            available.offer(i);
        }

        long time = 0;

        for (int i = 0; i < m; i++) {
            time = Math.max(time, i);

            // Move all servers that have become free
            while (!busy.isEmpty() && busy.peek()[0] <= time) {
                available.offer(busy.poll()[1]);
            }

            // If no server is available, advance time
            if (available.isEmpty()) {
                time = busy.peek()[0];

                while (!busy.isEmpty() && busy.peek()[0] <= time) {
                    available.offer(busy.poll()[1]);
                }
            }

            int server = available.poll();
            ans[i] = server;

            busy.offer(new int[]{
                (int)(time + tasks[i]), server
            });
        }

        return ans;
    }
}