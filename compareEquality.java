public class compareEquality {
    public static void main(String[] args) {

        int arr1[] = {2,5,5};
        int arr2[] = {2,4,5};

        boolean equal = true;

        for(int i = 0; i < arr1.length; i++){
            if(arr1[i] != arr2[i]){
                equal = false;
                break;
            }
        }

        if(equal)
            System.out.println("Equal Arrays");
        else
            System.out.println("Not Equal Arrays");
    }
}