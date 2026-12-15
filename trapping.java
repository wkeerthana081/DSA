public class trapping {
    public static void main(String[] args) {
        int[] arr = {4, 2, 0, 3, 2, 5};

        int n = arr.length;
        int totalWater = 0;

        for (int i = 0; i < n; i++) {
            int leftMax = arr[i];
            int rightMax = arr[i];

            for (int j = 0; j <= i; j++) {
                if (arr[j] > leftMax) {
                    leftMax = arr[j];
                }
            }

            for (int j = i; j < n; j++) {
                if (arr[j] > rightMax) {
                    rightMax = arr[j];
                }
            }

            int water = Math.min(leftMax, rightMax) - arr[i];
            totalWater += water;
        }

        System.out.println("Trapped Water: " + totalWater + " Units");
    }
}