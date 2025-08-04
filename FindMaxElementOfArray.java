public class FindMaxElementOfArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 55, 6, 2000 };
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Enter the MAX Element of an Array: " + max);
    }
}
