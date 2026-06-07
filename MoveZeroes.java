public class MoveZeroes {
    public static void main(String[] args) {
        int arr[] = {0, 3, 0, 5, 6, 0, 7};

        int j = 0;

        // Move non-zero elements forward
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != 0) {
                arr[j] = arr[i];
                j++;
            }
        }

        // Fill remaining positions with 0
        while(j < arr.length) {
            arr[j] = 0;
            j++;
        }

        // Print result
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}