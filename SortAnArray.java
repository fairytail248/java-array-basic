import java.util.Arrays;

public class SortAnArray {
    public static void main(String[] args) {
        int[] arr = { 1, 22, 33, 5, 6, 3, 2, 60 };
        Arrays.sort(arr);
        System.out.println("Sorted array: ");
        for (int num : arr) {
            System.out.println(num + "");
        }
        System.out.println();
    }
}
