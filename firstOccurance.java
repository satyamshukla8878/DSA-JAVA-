import java.util.Scanner;
public class firstOccurance {
    public static void main(String[] args) {
        int arr[] = {3,1,2,5,5,5,6,6,67};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        for(int i= 0;i<arr.length;i++){
            if(num==arr[i]){
                System.out.println("Number is found at index -->>"+ i);
                break;5
                
            }

        }

    }
    
}
