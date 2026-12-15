public class countPositive {
    public static void main(String[] args) {
        int[] arr = {1, -2, 3};
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                int sum = 0;
                for(int k = i; k <= j; k++){
                    sum = sum + arr[k];
                }
                if(sum > 0){
                    count++;
                }
            }
        }
        System.out.println("positive subarrays count:" + count);
    }
}
