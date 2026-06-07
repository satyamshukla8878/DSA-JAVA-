public class maxMin {
    public static void main(String[] args) {
        int arr[] = {2,4,6,12,56,23,45};

        int max = arr[0];
        int min = arr[0];

        for(int i = 1; i < arr.length; i++) {

            if(arr[i] > max)
                max = arr[i];

            if(arr[i] < min)
                min = arr[i];
        }

        System.out.println("Maximum value = " + max);
        System.out.println("Minimum value = " + min);
    }
}