package Dsa_with_basic_question.StringBuffer;
public class String_buffer {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Hello");

        sb.append(" Java");

        System.out.println(sb);

        sb.reverse();

        System.out.println(sb);
    }
}

// output:
// Hello Java
// avaJ olleH