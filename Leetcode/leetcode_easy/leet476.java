
public class leet476 {

    public static int findComplement(int num) {

        if(num == 0){
            return 1;
        }

        int no_of_bits = (int)(Math.log(num) / Math.log(2)) + 1;

        int mask = (1 << no_of_bits) - 1;

        return num ^ mask;
    }

    public static void main(String[] args) {

        int num = 5;

        int result = findComplement(num);

        System.out.println(result);
    }
}

// output:2
