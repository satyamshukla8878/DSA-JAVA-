import java.util.ArrayList;
public class separatearray {
        public static void main(String[] args) {

            int[] arr = {1, 2, 3, 4, 5, 6};

            ArrayList<Integer> even = new ArrayList<>();
            ArrayList<Integer> odd = new ArrayList<>();

            for (int num : arr) {
                if (num % 2 == 0) {
                    even.add(num);
                } else {
                    odd.add(num);
                }
            }

            System.out.println("Even elements: " + even);
            System.out.println("Odd elements: " + odd);
        }
    }