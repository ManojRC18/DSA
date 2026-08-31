package slidingwindow;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;

//Optimal solution cleaner version
class Main {

    static int longestRepeatingCharacterReplace(String s, int k) {

        int left = 0;
        int longest = 0;
        int maxFreq = 0;

        Map<Character, Integer> count = new HashMap<>();

        for (int right = 0; right<s.length(); right++) {

            char currentChar = s.charAt(right);
            count.put(currentChar, count.getOrDefault(currentChar, 0) + 1);
            maxFreq = Math.max(maxFreq, count.get(currentChar));

            while((right - left + 1) - maxFreq > k) {

                char leftChar = s.charAt(left);
                count.put(leftChar, count.get(leftChar) - 1);
                left++;
            }

            longest = Math.max(longest, right - left + 1);
        }

        return longest;
    }

    public static void main(String[] args) {
        System.out.println(longestRepeatingCharacterReplace("AABAB", 1));
    }
}


//class Main {
//
//    static int longestRepeatingCharacterReplace(String s, int k) {
//
//        int left = 0;
//        int longest = 0;
//        int maxFreq = 0;
//
//        Map<Character, Integer> count = new HashMap<>();
//
//        for (int right = 0; right<s.length(); right++) {
//
//            char currentChar = s.charAt(right);
//            count.put(currentChar, count.getOrDefault(currentChar, 0) + 1);
//            maxFreq = Math.max(maxFreq, count.get(currentChar));
//            int windowSize = right - left + 1;
//            int replacementNeeded = windowSize - maxFreq;
//
//            while(replacementNeeded > k) {
//                count.put(s.charAt(left), count.get(s.charAt(left)) - 1);
//                left++;
//
//                windowSize = right - left + 1;
//                replacementNeeded = windowSize - maxFreq;
//            }
//
//            longest = Math.max(longest, windowSize);
//        }
//
//        return longest;
//    }
//
//    public static void main(String[] args) {
//        System.out.println(longestRepeatingCharacterReplace("AABAB", 1));
//    }
//}

//class Main {
//
//    static int longestRepeatingCharacterReplace(String s, int k) {
//
//        int n = s.length();
//        int longest = 0;
//
//        for (int i = 0; i < n; i++) {
//
//            Map<Character, Integer> count = new HashMap<>();
//            int maxFreq = 0;
//
//            for (int j = i; j < n; j++) {
//
//                char current = s.charAt(j);
//
//                count.put(current, count.getOrDefault(current, 0) + 1);
//
//                maxFreq = Math.max(maxFreq, count.get(current));
//
//                int windowSize = j - i + 1;
//                int replacementsNeeded = windowSize - maxFreq;
//
//                if (replacementsNeeded <= k) {
//                    longest = Math.max(longest, windowSize);
//                }
//            }
//        }
//
//        return longest;
//    }
//
//    public static void main(String[] args) {
//        System.out.println(longestRepeatingCharacterReplace("AABAB", 1));
//    }
//}
