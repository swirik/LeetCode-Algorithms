/*
Using fast and slow pointer.


 */


public class Middle {
    public static void main(String[] args) {
        int[] nums = new int[] {1,2,3,4,5,7,6,7};
        int slow = 0;
        int fast = 0;
        while(fast < nums.length - 1) {
            fast += 2;
            slow += 1;
        }
        System.out.println("Middle value is: " + nums[slow]);
    }
}
