
import java.util.*;

class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;

        List<Integer>[] tree = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            tree[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++) {
            tree[parent[i]].add(i);
        }

        int[] newParent = parent.clone();
        int[] last = new int[26];
        Arrays.fill(last, -1);

        int[] stack = new int[n];
        int[] iter = new int[n];
        int[] saved = new int[n];
        int[] order = new int[n];

        int top = 0, count = 0;
        stack[top++] = 0;

        while (top > 0) {
            int node = stack[top - 1];

            if (iter[node] == 0) {
                int c = s.charAt(node) - 'a';
                saved[node] = last[c];

                if (node != 0 && last[c] != -1) {
                    newParent[node] = last[c];
                }

                last[c] = node;
                order[count++] = node;
            }

            if (iter[node] < tree[node].size()) {
                int child = tree[node].get(iter[node]++);
                stack[top++] = child;
            } else {
                int c = s.charAt(node) - 'a';
                last[c] = saved[node];
                top--;
            }
        }

        int[] ans = new int[n];
        Arrays.fill(ans, 1);

        for (int i = count - 1; i > 0; i--) {
            int node = order[i];
            ans[newParent[node]] += ans[node];
        }

        return ans;
    }
}
