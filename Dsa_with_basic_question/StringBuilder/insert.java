package Dsa_with_basic_question.StringBuilder;

public class insert {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello");

        sb.insert(5, " World");

        System.out.println(sb);
    }
}

// output:Hello World