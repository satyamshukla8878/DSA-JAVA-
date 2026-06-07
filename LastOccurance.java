import java.util.Scanner;

public class LastOccurance {
    public static void main(String[] args) {

        int arr[] = {3, 1, 2, 5, 5, 5, 6, 6, 67};

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");

        int num = sc.nextInt();

        int index = -1;

        for(int i = arr.length - 1; i >= 0; i--) {
            if(arr[i] == num) {
                index = i;
                break;
            }
        }

        if(index != -1)
            System.out.println("Last occurrence index: " + index);
        else
            System.out.println("Number not found");
    }
}