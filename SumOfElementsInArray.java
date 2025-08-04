public class SumOfElementsInArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        System.out.println("Enter the sum of the Elements: " + sum);
    }
}
