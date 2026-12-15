import java.util.Scanner;

public class MinSubArrayK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter K:");
        int k = sc.nextInt();

        if (k <= 0 || k > n) {
            System.out.println("Invalid K");
            return;
        }

        int min = Integer.MAX_VALUE;

        for (int i = 0; i <= n - k; i++) {
            int sum = 0;

            for (int j = i; j < i + k; j++) {
                sum += arr[j];
            }

            if (sum < min) {
                min = sum;
            }
        }

        System.out.println("Minimum sum: " + min);
    }
}