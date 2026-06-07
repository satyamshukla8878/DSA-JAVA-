public class Palindrome {
    public static void main(String[] args) {

        String str = "madam";

        // reverse the string
        String rev = new StringBuilder(str).reverse().toString();

        // check original and reversed string
        if(str.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}