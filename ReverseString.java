public class ReverseString {
    public static void main(String[] args) {
        if (Solution("HEh=llo")) {
            System.out.println("PALINDROME");
        }
        else
            System.out.println("NOT PALINDROME");

    }

    public static boolean Solution(String string) {
        String reversedString = "";
        char ch;
        for (int i = 0; i < string.length(); i++) {
            ch = string.charAt(i);
            reversedString = ch + reversedString;
        }
        return reversedString.equalsIgnoreCase(string);
    }
}
