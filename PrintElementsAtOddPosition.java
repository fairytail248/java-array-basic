public class PrintElementsAtOddPosition {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 56, 7, 8, 9 };
        System.out.println("Elements at Odd position: ");
        for (int i = 1; i < arr.length; i += 2) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }

}
