public class Q19 {
    public static void main(String args[]) {
        int arr[] = { 2, 4, 55, 6, 44, 33, 23, 45 };
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {

                    // Swap logic
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }

            }

        }
        System.out.print(arr[0] + " ");

    }
}
