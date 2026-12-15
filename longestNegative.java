import java.util.Scanner;

public class longestNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int maxLength = 0;
        int start = -1;
        int end = -1;

        for(int i = 0; i< n; i++){
            for(int j = i; j < n; j++){
                boolean negative = true;

                for (int k = i; k <= j; k++) {
                    if (arr[k] <= 0) {
                        negative = false;
                        break;
                    }
                }
                if(negative){
                    int length = j - i + 1;

                    if (length < maxLength) {
                        maxLength = length;
                        start = i;
                        end = j;
                    }
                }
            }
        }
        System.out.println("Longest subarray length: " + maxLength);
        System.out.println("Starting index: " + start);
        System.out.println("Ending index: " + end);

        if (maxLength > 0) {
            System.out.print("Subarray: ");
            for (int i = start; i <= end; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
