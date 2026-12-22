class Solution {
    public boolean primeSubOperation(int[] nums) {
        int maxVal = 1000;
        boolean[] isPrime = new boolean[maxVal + 1];
        for (int i = 2; i <= maxVal; i++) {
            isPrime[i] = true;
        }
        for (int i = 2; i * i <= maxVal; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= maxVal; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        int prev = 0;
        for (int num : nums) {
            if (num <= prev) {
                return false;
            }
            int limit = num - prev;
            int chosenPrime = 0;
            for (int p = limit - 1; p >= 2; p--) {
                if (isPrime[p]) {
                    chosenPrime = p;
                    break;
                }
            }
            prev = num - chosenPrime;
        }

        return true;
    }
}