package Dsa_with_basic_question.StringBuilder;
public class reverse_string_StringBuilder {
    public static void main(String[] args) {

        String s = "hello";

        StringBuilder sb = new StringBuilder(s);

        sb.reverse();

        System.out.println(sb.toString());
    }
}

// output:olleh
