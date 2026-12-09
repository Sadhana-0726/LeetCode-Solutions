class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        boolean[][] canReplace = new boolean[128][128];
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        for (int i = 0; i <= n - m; i++) {
            boolean matches = true;
            for (int j = 0; j < m; j++) {
                char from = sub.charAt(j);
                char to = s.charAt(i + j);
                if (!canReplace[from][to]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return true;
            }
        }

        return false;
    }
}