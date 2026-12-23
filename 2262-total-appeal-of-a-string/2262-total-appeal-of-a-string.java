
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];

        long ans = 0;
        long current = 0;

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            current += i - last[ch];

            ans += current;

            last[ch] = i;
        }

        return ans;
    }
}
