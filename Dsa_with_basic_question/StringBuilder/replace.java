package Dsa_with_basic_question.StringBuilder;

public class replace {
    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Hello World");

        sb.replace(6, 11, "Java");

        System.out.println(sb);
    }
}


// output:Hello Java