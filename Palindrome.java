public class Palindrome {
    public static void main(String[] args) {
        int number = 523;
        if (Solution(number)) {
            System.out.println("Palindrome!");
        }
        else {
            System.out.println("Not Palindrome");
        }
    }

    public static boolean Solution (int number) {
            int originalNumber = number;
            int reversedNumber = 0;
            while(number > 0) {
                reversedNumber = reversedNumber * 10 + number % 10;
                number /= 10;
            }

            return reversedNumber == originalNumber;
        }
}
