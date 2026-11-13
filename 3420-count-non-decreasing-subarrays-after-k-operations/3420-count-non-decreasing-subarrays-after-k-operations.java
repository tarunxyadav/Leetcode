
class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        long ans = 0;

        for (int i = 0; i < n; i++) {
            long operations = 0;
            int maxSoFar = nums[i];

            for (int j = i; j < n; j++) {
                maxSoFar = Math.max(maxSoFar, nums[j]);

                operations += maxSoFar - nums[j];

                if (operations > k) {
                    break;
                }

                ans++;
            }
        }

        return ans;
    }
}
