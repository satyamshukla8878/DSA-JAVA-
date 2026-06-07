
public class ReplaceZeroWithOne {
    public static void main(String[] args) {

        int arr[] = {3, 0, 6, 0, 8, 0, 4};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                arr[i] = 1;   // zero ko 1 se replace
            }
        }

        // updated array print
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}