public class RomanToInteger {
    public static void main(String[] args) {
        System.out.println("Output: " + solution("MCMXCIV"));
    }

    public static int solution(String s) {
        int n = s.length();
        int total = 0;

        for (int i = 0; i < n; i++) {
            int curr = val(s.charAt(i));

            if (i + 1 < n && curr < val(s.charAt(i + 1))) {
                total -= curr;
            }
            else {
                total += curr;
            }
        }
        return total;
    }

    private static int val(char c) {
        switch (c) {
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
            default:
                return 0;
        }
    }


}
