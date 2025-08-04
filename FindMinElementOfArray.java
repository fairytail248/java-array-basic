public class FindMinElementOfArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 4, 5, 5, 6, 6, 6, 65, 4, 5, 9 };
        int min = arr[0];
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }
        System.out.println("Enter the minimum number of an Array: " + min);
    }
}
