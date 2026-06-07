public class SumEvenOdd {
    public static void main(String[] args) {

        int arr[] = {3, 4, 1, 2, 6, 4, 78, 3, 4};

        int evenSum = 0;
        int oddSum = 0;

        for(int i = 0; i < arr.length; i++) {

            if(arr[i] % 2 == 0) {
                evenSum = evenSum + arr[i];
            }
            else {
                oddSum = oddSum + arr[i];
            }
        }

        System.out.println("Sum of even elements = " + evenSum);
        System.out.println("Sum of odd elements = " + oddSum);
    }
}