
import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;

        HashSet<Integer> set = new HashSet<>();

        boolean found = false;

        for (int num : arr) {
            int required = target - num;

            if (set.contains(required)) {
                System.out.println("Pair: " + required + ", " + num);
                found = true;
                break;
            }

            set.add(num);
        }

        if (!found)
            System.out.println("Pair not found");
    }
}
