public class leet796 {

    public static boolean rotateString(String s, String goal) {
        int m = s.length();
        int n = goal.length();

        if (m == n && (s + s).contains(goal)) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        String s = "abcde";
        String goal = "cdeab";

        System.out.println(rotateString(s, goal));
    }
}

// output:true