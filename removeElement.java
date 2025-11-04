
public class removeElement {
    public static void main(String[] args) {
        //int val = 2;
        int val = 3;
        //int[] nums = new int[] {0,1,2,2,3,0,4,2};
        int[] nums = new int[] {3,2,2,3};
        System.out.println(solution2(nums, val));
    }

    public static int solution(int[] nums, int val) {
        int right = nums.length - 1;
        int left = 0;

        while ( left <= right) {

            if (nums[left] == val) {
                nums[left] = nums[right];
                right--;
            }

            else {
                left++;
            }
        }
        return left;
    }

    public static int solution2(int[] nums, int val) {

        int left = 0;
        int right;

        for (right = 0; right < nums.length; right++) {

            if (nums[right] != val) {

                nums[left] = nums[right];
                left++;

            }
        }

        return left;
    }

}
