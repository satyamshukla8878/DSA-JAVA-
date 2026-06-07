public class ReplaceOccurance {

    public static void main(String[] args) {

        int[] arr = {5, 2, 9, 1, 3, 2, 2};

        int oldElement = 2;   // replace karna hai
        int newElement = 7;   // jis se replace karna hai

        // loop to replace occurrences
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == oldElement) {
                arr[i] = newElement;
            }
        }

        // print updated array
        System.out.println("Updated array:");

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
    

