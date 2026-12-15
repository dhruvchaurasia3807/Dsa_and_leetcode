
public class leet2696_appraoch2{

    public static int minLength(String s) {

        while (s.contains("AB") || s.contains("CD")) {

            if (s.contains("AB")) {
                s = s.replaceFirst("AB", "");
            }
            else if (s.contains("CD")) {
                s = s.replaceFirst("CD", "");
            }
        }

        return s.length();
    }

    public static void main(String[] args) {

        String s = "ABFCACDB";

        System.out.println(minLength(s));
    }
}

// output:2