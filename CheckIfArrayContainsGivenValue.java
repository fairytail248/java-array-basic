public class CheckIfArrayContainsGivenValue {
    public static void main(String[] args) {
        int[] arr = { 20, 30, 40, 50 };
        int Element = 40;
        boolean found = false;

        for (int num : arr) {
            if (num == Element) {
                found = true;
            }
        }

        if (found) {
            System.out.println("The Array of an Element is founded: " + Element);
        } else {
            System.out.println("The of Array is notFound: " + Element);
        }
    }
}
