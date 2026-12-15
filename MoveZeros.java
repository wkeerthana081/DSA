//Brute force
import java.util.Arrays;
public class MoveZeros {
    public static void main(String[] args) {
        int[] arr = {0, 15, 0, 25, 40, 0, 10};
        int[] result = new int[arr.length];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                result[index] = arr[i];
                index++;
            }
        }
        System.out.println(Arrays.toString(result));
    }
}