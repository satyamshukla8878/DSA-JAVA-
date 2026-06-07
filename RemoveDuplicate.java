import java.util.Arrays;

public class RemoveDuplicate {
    public static void main(String[] args) {

        int arr[] = {2, 4, 2, 6, 4, 7, 8};

        Arrays.sort(arr);   // Step 1: sort array

        int j = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                arr[j] = arr[i];
                j++;
            }
        }

        arr[j] = arr[arr.length - 1];
        j++;

        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < j; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}