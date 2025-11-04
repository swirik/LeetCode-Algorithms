import java.util.Arrays;
import java.util.HashMap;

public class TwoSumOptimized {
    public static void main(String[] args) {
        int[] array = new int[] {2,9,13,17};
        int target = 15;
        System.out.println(Arrays.toString(Solution(array, target)));
    }

    public static int[] Solution(int[] array, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            int complement = target - array[i];
            if(map.containsKey(complement)) {
                return new int[] {array[map.get(complement)], array[i]};
            }
            map.put(array[i], i);
        }
        return null;
    }
}