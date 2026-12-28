package Dsa_with_basic_question.TwoPointer.Opposite_direction;
import java.util.*;
public class two_sum2 {
    static int[] find_target(int[] arr,int target){
       
        int left = 0;
        int right = arr.length -1;
        while(left < right){
            int sum = arr[left] + arr[right];

            if(sum == target){
                return new int[]{left ,right };
            }
            else if(sum < target){
                left ++;
            }
            else{
                right --;
            }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int[] arr = {2,7,11,15};
        int target = 9;
        int[] result = find_target(arr,target);
        System.out.print(Arrays.toString(result));
    }
}

// output:[0, 1]
