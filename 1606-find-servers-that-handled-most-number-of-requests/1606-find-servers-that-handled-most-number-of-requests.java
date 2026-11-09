class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {

        int[] count = new int[k];

        // Available server IDs
        TreeSet<Integer> available = new TreeSet<>();

        // Busy servers: [finish time, server ID]
        PriorityQueue<int[]> busy = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        for (int i = 0; i < k; i++) {
            available.add(i);
        }

        for (int i = 0; i < arrival.length; i++) {

            // Release completed servers
            while (!busy.isEmpty() && busy.peek()[0] <= arrival[i]) {
                int[] current = busy.poll();
                available.add(current[1]);
            }

            // All servers are busy
            if (available.isEmpty()) {
                continue;
            }

            // Preferred server
            int preferred = i % k;

            // Find the next available server
            Integer server = available.ceiling(preferred);

            // Wrap around if necessary
            if (server == null) {
                server = available.first();
            }

            // Assign request
            available.remove(server);
            count[server]++;

            busy.offer(new int[]{
                arrival[i] + load[i],
                server
            });
        }

        // Find maximum requests handled
        int max = 0;
        for (int c : count) {
            max = Math.max(max, c);
        }

        // Collect busiest servers
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            if (count[i] == max) {
                ans.add(i);
            }
        }

        return ans;
    }
}