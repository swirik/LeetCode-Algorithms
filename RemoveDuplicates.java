import java.util.Arrays;
import java.util.HashMap;

public class RemoveDuplicates {
    public static void main(String[] args) {

        int[] array = new int[] {0,0,1,1,1,2,2,3,3,4};
        System.out.println("Output = " + solution(array)); 
        
    }

    public static int solution(int[] array) {

        int left = 0;
        int right;

        for (right = 1 ; right < array.length; right++) {

            if (array[right] != array[left]) {
                left++;
                array[left] = array[right];
            }
        }
        return left + 1;
    }
}
