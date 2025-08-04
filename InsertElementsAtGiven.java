import java.util.Arrays;

public class InsertElementsAtGiven {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 40, 50 };
        int element = 30;
        int index = 2;

        int[] newArr = new int[arr.length + 1];

        for (int i = 0, j = 0; i < newArr.length; i++) {
            if (i == index) {
                newArr[i] = element;
            } else {
                newArr[i] = arr[j++];
            }
        }

        System.out.println("Array after insertion: " + Arrays.toString(newArr));
    }
}
