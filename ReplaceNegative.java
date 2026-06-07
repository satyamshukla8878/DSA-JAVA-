public class ReplaceNegative {
    public static void main(String[] args) {

        int arr[] = {3, -5, 6, -2, 8, -1, 4};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                arr[i] = 0;   // negative number ko 0 se replace
            }
        }

        // updated array print
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}