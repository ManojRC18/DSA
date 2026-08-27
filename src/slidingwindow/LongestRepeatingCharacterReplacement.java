package slidingwindow;
import java.util.HashMap;
import java.util.Map;

class Main {

    static int longestRepeatingCharacterReplace(String s, int k) {

        int n = s.length();
        int longest = 0;

        for (int i = 0; i < n; i++) {

            Map<Character, Integer> count = new HashMap<>();
            int maxFreq = 0;

            for (int j = i; j < n; j++) {

                char current = s.charAt(j);

                count.put(current, count.getOrDefault(current, 0) + 1);

                maxFreq = Math.max(maxFreq, count.get(current));

                int windowSize = j - i + 1;
                int replacementsNeeded = windowSize - maxFreq;

                if (replacementsNeeded <= k) {
                    longest = Math.max(longest, windowSize);
                }
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        System.out.println(longestRepeatingCharacterReplace("AABAB", 1));
    }
}
