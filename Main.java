public class Main {

    public static void main(String[] args) {
        String haystack = "sadbutsad";
        String needle = "sads";
        if (findOccurence(haystack, needle)) {
            System.out.println("CORRECT");
        }
        else {
            System.out.println("NOPE");
        }
    }

    public static boolean findOccurence(String haystack, String needle) {
        int length = needle.length();
        int left;
        int right = 0;

        for (left = 0; left < length; left++) {
            if (needle.indexOf(left) == (haystack.indexOf(right))) {
                right++;
            }
            else if (needle.charAt(left) != (haystack.charAt(right))) {
                break;
            }
        }
        return left == length;
    }

    public static boolean findOccurrence(String haystack, String needle) {
        int hLen = haystack.length();
        int nLen = needle.length();

        if (nLen == 0 || nLen > hLen) return false;

        for (int i = 0; i <= hLen - nLen; i++) {
            int j = 0;
            while (j < nLen && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            if (j == nLen) return true;
        }

        return false; // no match found
    }
}
