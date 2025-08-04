import java.util.ArrayList;

public class RemoveSpecificElement {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        int remoteTo = 3;
        ArrayList<Integer> tempList = new ArrayList<>();
        for (int num : arr) {
            if (num != remoteTo) {
                tempList.add(num);
            }
        }
        System.out.println("After removing: " + remoteTo + ": " + tempList);
    }
}
