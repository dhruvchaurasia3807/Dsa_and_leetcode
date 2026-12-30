package Dsa_with_basic_question.SlidingWindow.Variable_size;

public class variable_size_window {

    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 2, 4, 3};

        int target = 7;

        int left = 0;
        int sum = 0;

        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < arr.length; right++) {

            // Expand window
            sum += arr[right];

            // Shrink window when condition is true
            while (sum >= target) {

                int length = right - left + 1;

                minLength = Math.min(minLength, length);

                // Remove left element
                sum -= arr[left];

                left++;
            }
        }

        System.out.println("Minimum Length: " + minLength);
    }
}

// output:Minimum Length: 2