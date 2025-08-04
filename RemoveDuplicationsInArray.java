import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicationsInArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 1, 3, 3, 3, 3, 4, 5, 6, 7, 7, 8, 9, 9 };
        Set<Integer> uniqueSet = new LinkedHashSet<>();
        for (int num : arr) {
            uniqueSet.add(num);
        }
        System.out.println("After removing of the Duplications: " + uniqueSet);
    }
}


