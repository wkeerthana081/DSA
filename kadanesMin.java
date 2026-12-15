import java.util.Scanner;

public class kadanesMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int currentSum = arr[0];
        int minSum = arr[0];

        for (int i = 1; i < n; i++) {
            currentSum = Math.min(arr[i], currentSum + arr[i]);
            minSum = Math.min(currentSum, minSum);
        }

        System.out.println("Min subarray sum: " + minSum);
    }
}