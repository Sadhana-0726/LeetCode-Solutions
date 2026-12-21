class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int[] prefix = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            prefix[i] = j;
            if (j < m) {
                j++;
            }
        }
        if (prefix[n - 1] < m) {
            return true;
        }

        int[] suffix = new int[n];
        int k = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (k >= 0 && t.charAt(k) != s.charAt(i)) {
                k--;
            }
            suffix[i] = k;
            if (k >= 0) {
                k--;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = (i == 0) ? -1 : prefix[i - 1];
            int right = (i == n - 1) ? m : suffix[i + 1];
            if (left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}