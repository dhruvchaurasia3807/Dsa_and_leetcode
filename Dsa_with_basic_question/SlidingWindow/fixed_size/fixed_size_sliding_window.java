package Dsa_with_basic_question.SlidingWindow.fixed_size;

public class fixed_size_sliding_window {
    public static void main(String[] args) {
        int[] arr = { 2, 1, 5, 1, 3, 2 };
        int k = 3;

        int sum = 0;
        // calculate first window sum
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int maxSum = sum;

        // sliding window
        for (int i = k; i < arr.length; i++) {
            // sum = sum - arr[i-k] + arr[i];
            sum = sum - arr[i - k];
            sum = sum + arr[i];

            maxSum = Math.max(maxSum, sum);
        }

        System.out.println("maximum sum = " + maxSum);

    }
}

// output:maximum sum = 9