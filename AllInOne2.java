import java.util.Arrays;

public class AllInOne2 {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 30, 3, 4, 5, 6, 10, 40, 55 };

        int evenCount = 0, oddCount = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("Even Count: " + evenCount);
        System.out.println("Odd Count: " + oddCount);

        int key = 30;
        boolean found = false;
        for (int i = 0; i <= arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Elements is not found");
        }

        System.out.println("Reverse array: ");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.println(arr[i] + " ");
        }

        Arrays.sort(arr);
        System.out.println("Sorted Array: ");
        for (int num : arr) {
            System.out.println(num + " ");
        }
        System.out.println();

        System.out.println("Elements at even position: ");
        for (int i = 0; i < arr.length; i += 2) {
            System.out.println(arr[i] + " ");
        }

        System.out.println("Elements at Odd postion: ");
        for (int i = 1; i < arr.length; i += 2) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();

    }
}
