package slidingwindow;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;


//Optimized sliding window solution using HashMap and Java Streams but still not the most efficient solution/O(n)
public class PermutationInString {

    static boolean permutationInStr(String s1, String s2) {

            if(s1.length() > s2.length()){
                return false;
            }

            Map<Character, Integer> s1count = s1.chars().mapToObj(c -> (char) c).collect(Collectors.toMap(ch -> ch, ch -> 1, Integer::sum));

            Map<Character, Integer> s2count = new HashMap<>();

            int matches = 0;

            for(int i = 0; i<s1.length(); i++){
                char currentChar = s2.charAt(i);
                s2count.put(currentChar, s2count.getOrDefault(currentChar, 0) + 1);

                if(s1count.containsKey(currentChar) && s2count.get(currentChar).equals(s1count.get(currentChar))){
                    matches++;
                }

            }
                if (matches == s1count.size()) {
                    return true;
                }

            int left = 0;

            for(int right = s1.length(); right<s2.length(); right++){
                char outgoingChar = s2.charAt(left);
                int outgoingCharFrequency = s2count.get(outgoingChar);

                if(s1count.containsKey(outgoingChar) && outgoingCharFrequency == s1count.get(outgoingChar)){
                    matches--;
                }
                if(outgoingCharFrequency == 1 && !s1count.containsKey(outgoingChar)){
                    s2count.remove(outgoingChar);
                }
                else if(s1count.containsKey(outgoingChar) && outgoingCharFrequency > 1){
                    s2count.put(outgoingChar, outgoingCharFrequency - 1);
                    if(s2count.get(outgoingChar).equals(s1count.get(outgoingChar))){
                        matches++;
                    }
                    else {
                        matches--;
                    }
                }

                char incomingChar = s2.charAt(right);

                s2count.put(incomingChar, s2count.getOrDefault(incomingChar, 0) + 1);
                int incomingCharFrequency = s2count.get(incomingChar);

                if (s1count.containsKey(incomingChar) && incomingCharFrequency == s1count.get(incomingChar)){
                    matches++;
                }
                else {
                    matches--;
                }

                left++;


                if(matches == s1count.size()){
                    return true;
                }

            }
            return false;
        }

    public static void main(String args[]) {
        System.out.println(permutationInStr("ab", "ba"));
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
