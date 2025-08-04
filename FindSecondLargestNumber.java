public class FindSecondLargestNumber {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, };
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && first != num) {
                second = num;

            }

        }
        if (second != Integer.MIN_VALUE) {
            System.out.println("second largest number is: " + second);
        } else {
            System.out.println("Second Largest Number is not found");
        }
    }
}
