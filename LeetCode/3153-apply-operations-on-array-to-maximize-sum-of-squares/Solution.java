class Solution {
    public int maxSum(List<Integer> nums, int k) {
        final int MOD = 1_000_000_007;
        int[] bitCount = new int[30];
        for (int num : nums) {
            for (int b = 0; b < 30; b++) {
                if ((num & (1 << b)) != 0) {
                    bitCount[b]++;
                }
            }
        }
        long ans = 0;
        for (int i = 0; i < k; i++) {
            long val = 0;
            for (int b = 0; b < 30; b++) {
                if (bitCount[b] > 0) {
                    val |= (1L << b);
                    bitCount[b]--;
                }
            }
            ans = (ans + (val * val) % MOD) % MOD;
        }
        return (int) ans;
    }
}