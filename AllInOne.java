public class AllInOne {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8 };
        int sum = 0, min = arr[0], max = arr[0];
        int length = arr.length;
        for (int i = 0; i <= arr.length - 1; i++) {
            for (int num : arr) {
                sum += num;
                if (num < min) {
                    min = num;
                }
                if (num > max) {
                    max = num;
                }
            }

        }
        double averages = (double) sum / length;
        System.out.println("Length of Array: " + length);
        System.out.println("Sum of Array: " + sum);
        System.out.println("Minimum number of an Array: " + min);
        System.out.println("Maximum number of an Array: " + max);
        System.out.println("Average of an Array: " + averages);
    }
}
