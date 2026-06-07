public class occurance {

    public static void main(String[] args) {

        int[] arr = {5, 2, 9, 1, 3, 2, 2};

        int element = 2;   // jis number ko count karna hai
        int count = 0;

        // loop to check occurrence
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == element) {
                count++;
            }
        }

        // result print
        System.out.println("Element " + element + " occurs " + count + " times.");
    }
}
    

