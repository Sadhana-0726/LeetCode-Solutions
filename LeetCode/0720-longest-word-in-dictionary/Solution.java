import java.util.*;

class Solution {
    public String longestWord(String[] words) {
        Set<String> dict = new HashSet<>(Arrays.asList(words));
        Arrays.sort(words, (a, b) -> {
            if (a.length() != b.length()) {
                return Integer.compare(a.length(), b.length());
            }
            return a.compareTo(b);
        });

        String best = "";
        for (String word : words) {
            boolean valid = true;
            for (int i = 1; i < word.length(); i++) {
                if (!dict.contains(word.substring(0, i))) {
                    valid = false;
                    break;
                }
            }
            if (valid && word.length() > best.length()) {
                best = word;
            }
        }
        return best;
    }
}