public class EvenOdd {

    public static void main(String[] args) {

        int[] arr = {5, 2, 9, 1, 3, 8, 4};

        int evenCount = 0;
        int oddCount = 0;

        // loop to check each element
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        // print result
        System.out.println("Number of even elements: " + evenCount);
        System.out.println("Number of odd elements: " + oddCount);
    }
}
    

