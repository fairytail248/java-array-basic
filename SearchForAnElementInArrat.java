public class SearchForAnElementInArrat {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 30, 50, 60 };
        int key = 30;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;
            }

        }
        if (!found) {
            System.out.println(("Element is not found"));
        }
    }
}
