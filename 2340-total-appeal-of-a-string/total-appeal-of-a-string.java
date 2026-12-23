class Solution {
    public long appealSum(String s) {
        long[] dp = new long[s.length()];
        int[] last = new int[128];
        Arrays.fill(last, -1);

        long ans = 0;

        for(int i = 0; i < s.length(); i++) {
            dp[i] = (i > 0 ? dp[i-1] : 0) + (long)(i - last[s.charAt(i)]);
            last[s.charAt(i)] = i;
            ans += dp[i];
        }

        return ans;
    }
}