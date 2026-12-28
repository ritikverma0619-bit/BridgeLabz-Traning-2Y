
public class Main {
    static boolean subsetSum(int[] arr, int index,
                             int sum, int target) {
        if (sum == target)
            return true;

        if (index == arr.length || sum > target)
            return false;

        if (subsetSum(arr, index + 1,
                      sum + arr[index], target))
            return true;

        return subsetSum(arr, index + 1, sum, target);
    }

    public static void main(String[] args) {
        int[] arr = {3, 34, 4, 12, 5, 2};
        int target = 9;

        System.out.println(
            subsetSum(arr, 0, 0, target)
        );
    }
}
