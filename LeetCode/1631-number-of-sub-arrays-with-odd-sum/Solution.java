class Solution {
    public int numOfSubarrays(int[] arr) {
        int MOD = 1000000007;
        int oddCount = 0;
        int evenCount = 1;
        int prefixSum = 0;
        long totalSubarrays = 0;

        for (int num : arr) {
            prefixSum += num;

            if (prefixSum % 2 == 0) {
                totalSubarrays = (totalSubarrays + oddCount) % MOD;
                evenCount++;
            } else {
                totalSubarrays = (totalSubarrays + evenCount) % MOD;
                oddCount++;
            }
        }

        return (int) totalSubarrays;
    }
}