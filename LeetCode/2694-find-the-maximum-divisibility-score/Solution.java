class Solution {
    public int maxDivScore(int[] nums, int[] divisors) {
        int maxScore = -1;
        int bestDivisor = Integer.MAX_VALUE;

        for (int d : divisors) {
            int score = 0;
            for (int x : nums) {
                if (x % d == 0) {
                    score++;
                }
            }

            if (score > maxScore || (score == maxScore && d < bestDivisor)) {
                maxScore = score;
                bestDivisor = d;
            }
        }

        return bestDivisor;
    }
}