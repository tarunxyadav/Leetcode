import java.util.*;

class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] ans = new boolean[requests.length];

        List<int[]> accepted = new ArrayList<>();

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int[] parent = new int[n];

            for (int j = 0; j < n; j++) {
                parent[j] = j;
            }

            for (int[] edge : accepted) {
                union(parent, edge[0], edge[1]);
            }

            union(parent, u, v);

            boolean valid = true;

            for (int[] r : restrictions) {
                if (find(parent, r[0]) == find(parent, r[1])) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                ans[i] = true;
                accepted.add(requests[i]);
            }
        }

        return ans;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }

    private void union(int[] parent, int a, int b) {
        int pa = find(parent, a);
        int pb = find(parent, b);

        if (pa != pb) {
            parent[pa] = pb;
        }
    }
}