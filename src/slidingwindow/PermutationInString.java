package slidingwindow;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;


//Optimized sliding window solution using HashMap and Java Streams but still not the most efficient solution/O(n)
public class PermutationInString {

    public boolean permutationInStr(String s1, String s2) {

        int m = s1.length();
        int n = s2.length();

        if (m > n) {
            return false;
        }

        Map<Character, Integer> target = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        // Build target frequencies and the first window.
        for (int i = 0; i < m; i++) {
            char targetChar = s1.charAt(i);
            char windowChar = s2.charAt(i);

            target.put(targetChar, target.getOrDefault(targetChar, 0) + 1);
            window.put(windowChar, window.getOrDefault(windowChar, 0) + 1);
        }

        // Count matching required character types.
        int matches = 0;
        for (Map.Entry<Character, Integer> entry : target.entrySet()) {
            char c = entry.getKey();
            if (entry.getValue().equals(window.get(c))) {
                matches++;
            }
        }

        if (matches == target.size()) {
            return true;
        }

        // Slide the fixed-size window.
        for (int right = m; right < n; right++) {
            char incoming = s2.charAt(right);
            char outgoing = s2.charAt(right - m);

            // Clean & readable: Catch the returned integer directly
            matches = updateWindow(incoming, 1, target, window, matches);
            matches = updateWindow(outgoing, -1, target, window, matches);

            if (matches == target.size()) {
                return true;
            }
        }

        return false;
    }

    // Changed return type from void to int
    static int updateWindow(
            char c,
            int delta,
            Map<Character, Integer> target,
            Map<Character, Integer> window,
            int matches) {

//         Only required character types affect matches. This condition avoids giving false output. Example: aa and aba
        if (target.containsKey(c)) {
            int oldFrequency = window.getOrDefault(c, 0);
            int targetFrequency = target.get(c);

            if (oldFrequency == targetFrequency) {
                matches--; // Modify primitive variable directly
            }
        }

        // Update the window frequency.
        int newFrequency = window.getOrDefault(c, 0) + delta;

        if (newFrequency == 0) {
            window.remove(c);
        } else {
            window.put(c, newFrequency);
        }

        if (target.containsKey(c)) {
            int updatedFrequency = window.getOrDefault(c, 0);
            int targetFrequency = target.get(c);

            if (updatedFrequency == targetFrequency) {
                matches++; // Modify primitive variable directly
            }
        }

        return matches;

        }

    public static void main(String args[]) {
        PermutationInString solution = new PermutationInString();
        System.out.println(solution.permutationInStr("aa", "aba"));
    }
    }







//package slidingwindow;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//
////Optimized sliding window solution using HashMap and Java Streams but still not the most efficient solution/O(n)
//public class PermutationInString {
//
//    static boolean PermutationInStr(String s1, String s2) {
//
//        if (s1.length() > s2.length()) {
//            return false;
//        }
//
//        Map<Character, Integer> s1count = s1.chars().mapToObj(c -> (char) c).collect(Collectors.toMap(ch -> ch, ch -> 1, Integer::sum));
//
//        Map<Character, Integer> s2count = s2.substring(0, s1.length()).chars().mapToObj(c -> (char) c).collect(Collectors.toMap(ch -> ch, ch -> 1, Integer::sum));
//
//        if (s1count.equals(s2count)) {
//            return true;
//        }
//
//        int left = 0;
//
//        for (int right = s1.length(); right < s2.length(); right++) {
//
//            char outgoingChar = s2.charAt(left);
//            int frequency = s2count.get(outgoingChar);
//
//            if (frequency == 1) {
//                s2count.remove(outgoingChar);
//            } else {
//                s2count.put(outgoingChar, s2count.get(outgoingChar) - 1);
//            }
//
//
//            char incomingChar = s2.charAt(right);
//            s2count.merge(incomingChar, 1, Integer::sum);
//
//
//            if (s1count.equals(s2count)) {
//                return true;
//            }
//
//            left++;
//        }
//        return false;
//    }
//
//    public static void main(String args[]) {
//        System.out.println(PermutationInStr("ab", "eidbaooo"));
//    }
//}



// Brute force
//public class PermutationInString {
//
//    static boolean permutationInStr(String s1, String s2) {
//
//        if (s1.length() > s2.length()) {
//            return false;
//        }
//
//        Map<Character, Integer> s1count = new HashMap<>();
//
//        for(int i = 0; i < s1.length(); i++){
//            char currentChar = s1.charAt(i);
//            s1count.put(currentChar, s1count.getOrDefault(currentChar, 0) + 1);
//        }
//
//        for(int i = 0; i < s2.length() - s1.length() + 1; i++){
//            Map<Character, Integer> window = new HashMap<>();
//
//            for(int j = i; j < i+s1.length(); j++){
//                char currentChar = s2.charAt(j);
//                window.put(currentChar, window.getOrDefault(currentChar, 0) + 1);
//            }
//
//            if(s1count.equals(window)){
//                return true;
//            }
//        }
//
//        return false;
//
//    }
//
//    public static void main(String args[]){
//        System.out.println(permutationInStr("ab", "eidbaooo"));
//    }
//}
