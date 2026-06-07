public class Q18 {
    public static void main(String[] args) {

        int arr[] = {3, 5, 6, 7, 4, 5, 3, 21, 3};

        // Bubble Sort for Descending Order
        for(int i = 0; i < arr.length - 1; i++) {

            for(int j = 0; j < arr.length - i - 1; j++) {

                if(arr[j] < arr[j + 1]) {

                    // Swap logic
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                }
            }
        }

        // Print sorted array
        System.out.println("Array in Descending Order:");

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}