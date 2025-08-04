public class PrintElementsAtEvenPosition {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 4, 5, 6, 6, 3, 5 };
        System.out.println("Elements at even position: ");
        for (int i = 0; i < arr.length; i += 2) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }
}
