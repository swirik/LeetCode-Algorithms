public class RadixSort {

    // Main Radix Sort
    public static void radixSort(int[] arr) {
        // Find the maximum number to know number of digits
        int max = arr[0];
        for (int num : arr)
            if (num > max) max = num;

        // Do counting sort for each digit
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(arr, exp);
        }
    }

    // Counting sort based on the digit represented by exp (1,10,100,…)
    private static void countingSortByDigit(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];  // 0–9 digits

        // Count occurrences of digits
        for (int num : arr) {
            int digit = (num / exp) % 10;
            count[digit]++;
        }

        // Cumulative count
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Build output (stable)
        for (int i = n - 1; i >= 0; i--) {
            int digit = (arr[i] / exp) % 10;
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Copy back
        System.arraycopy(output, 0, arr, 0, n);
    }

    public static void printArray(int[] arr) {
        for (int val : arr) System.out.print(val + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] numbers = {170, 45, 75, 90, 802, 24, 2, 66};

        System.out.println("Before Sorting:");
        printArray(numbers);

        radixSort(numbers);

        System.out.println("After Sorting:");
        printArray(numbers);
    }
}
