//Optimized
public class highestOP {
    public static void main(String[] args) {

        int[] arr = {45000, 65000, 35000, 90000, 65000, 80000};

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {

            if (num > largest) {
                secondLargest = largest;
                largest = num;
            }
            else if (num > secondLargest && num < largest) {
                secondLargest = num;
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("Second highest distinct salary does not exist");
        } else {
            System.out.println("Second Highest Salary: " + secondLargest);
        }
    }
}