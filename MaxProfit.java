//Brute force

public class MaxProfit {
    public static void main(String[] args) {

        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int maxSum = Integer.MIN_VALUE;
        int start = 0;
        int end = 0;

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;

            for (int j = i; j < arr.length; j++) {
                sum += arr[j];

                if (sum > maxSum) {
                    maxSum = sum;
                    start = i;
                    end = j;
                }
            }
        }

        System.out.println("Maximum Profit: " + maxSum);
        System.out.print("Subarray: [");

        for (int i = start; i <= end; i++) {
            System.out.print(arr[i]);

            if (i < end) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}