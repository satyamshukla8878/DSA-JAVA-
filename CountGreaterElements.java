public class CountGreaterElements {
    public static void main(String[] args) {

        int arr[] = {3, 7, 2, 9, 4, 1};
        int num = 4;   // given number

        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > num) {
                count++;
            }
        }

        System.out.println("Number of elements greater than " + num + " = " + count);
    }
}