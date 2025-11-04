public class SortColors {
    public static void main(String[] args) {
        int[] nums = new int[] {2,1,2,0,1,0};
        sortNums(nums);
    }

    public static void sortNums(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int i = 0;
        int temp;

        while (i <= right) {

            if (nums[i] == 0) {
                temp = nums[i];`
                nums[i] = nums[left];
                nums[left] = temp;
                left++;
                i++;
            }

            else if (nums[i] == 1) {
                i++;
            }

            else if (nums[i] == 2) {
                temp = nums[i];
                nums[i] = nums[right];
                nums[right] = temp;
                right--;

            }
        }
    }
}
