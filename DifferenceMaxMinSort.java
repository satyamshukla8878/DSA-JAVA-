import java.util.Arrays;

public class DifferenceMaxMinSort {
    public static void main(String[] args) {

        int arr[] = {3, 7, 2, 9, 4, 1};

        Arrays.sort(arr);   // array ascending order me sort

        int smallest = arr[0];
        int greatest = arr[arr.length - 1];

        int difference = greatest - smallest;

        System.out.println("Smallest element = " + smallest);
        System.out.println("Greatest element = " + greatest);
        System.out.println("Difference = " + difference);
    }
}