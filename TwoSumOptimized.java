//Optimized

import java.util.HashSet;
public class TwoSumOptimized {
    public static void main(String[] args) {
        int[] arr = {10, 20, 35, 40, 50, 60};
        int target = 90;
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            int complement = target - num;

            if (set.contains(complement)) {
                System.out.println(complement + " + " + num + " = " + target);
                break;
            }

            set.add(num);
        }
    }
}
