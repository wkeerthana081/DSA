//Brute Force

public class SecondHighest {
    public static void main(String[] args) {
        int[] arr = {45000, 65000, 35000, 90000, 65000, 80000};

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        int largest = arr[n - 1];
        boolean found = false;

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] < largest) {
                System.out.println("Second Highest Salary: " + arr[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Second highest distinct salary does not exist");
        }
    }
}