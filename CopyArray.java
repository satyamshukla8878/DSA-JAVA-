public class CopyArray {
    public static void main(String[] args) {

        // Original array
        int[] arr1 = {5, 2, 9, 1, 3};

        // Create another array
        int[] arr2 = new int[arr1.length];

        // Copy elements
        for (int i = 0; i < arr1.length; i++) {

            arr2[i] = arr1[i];
        }

        // Print copied array
        System.out.println("Copied array elements:");

        for (int i = 0; i < arr2.length; i++) {

            System.out.print(arr2[i] + " ");
        }
    }
}