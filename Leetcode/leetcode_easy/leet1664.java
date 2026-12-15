
import java.util.HashSet;

public class leet1664 {

    public static int countConsistentStrings(String allowed, String[] words) {

        // Create a set of allowed characters
        HashSet<Character> allowedSet = new HashSet<>();

        for (int i = 0; i < allowed.length(); i++) {
            allowedSet.add(allowed.charAt(i));
        }

        int count = 0;

        // Iterate over each word
        for (int i = 0; i < words.length; i++) {

            boolean allCharAllowed = true;

            // Check every character of the word
            for (int j = 0; j < words[i].length(); j++) {

                char ch = words[i].charAt(j);

                if (!allowedSet.contains(ch)) {
                    allCharAllowed = false;
                    break;
                }
            }

            if (allCharAllowed) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        String allowed = "ab";
        String[] words = {"ad", "bd", "aaab", "baa", "badab"};

        int result = countConsistentStrings(allowed, words);

        System.out.println(result);
    }
}

// output:2