//Optimized

public class MissingOP {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6, 7};
        int n = 7;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int i = 0; i < arr.length; i++) {
            actualSum += arr[i];
        }
        int missing = expectedSum - actualSum;
        System.out.println("Missing ID: " + missing);
    }
}