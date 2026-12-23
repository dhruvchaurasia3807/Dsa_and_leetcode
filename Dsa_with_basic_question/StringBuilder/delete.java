package Dsa_with_basic_question.StringBuilder;
public class delete {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello World");

        sb.delete(5, 11);

        System.out.println(sb);
    }
}

// output:Hello