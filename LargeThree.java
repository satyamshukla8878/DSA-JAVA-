import java.util.Arrays;

public class LargeThree {
    public static void main(String[] args) {
        int arr[] = { 3, 4, 1, 2, 6, 4, 78, 3, 4 };

        Arrays.sort(arr);

        int count = 0;
        int last = Integer.MIN_VALUE;

        for(int i = arr.length-1; i >= 0; i--){
            if(arr[i] != last){
                System.out.print(arr[i] + " ");
                last = arr[i];
                count++;
            }
            if(count == 3)
                break;
        }
    }
}