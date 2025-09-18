public class palindrome {
    public static void main(String[] args) {
       
        int num1 = 121;
        int reversed1 = 0;
        int temp1 = num1;
        while (temp1 > 0) {
            int digit = temp1 % 10; 
            reversed1 = reversed1 * 10 + digit; 
            temp1 = temp1 / 10;
        }
        if (reversed1 == num1) {
            System.out.println("Palindrome"); 
        } else {
            System.out.println("Not Palindrome");
        }
        int num2 = 12321;
        int reversed2 = 0;
        int temp2 = num2;
        while (temp2 > 0) {
            int digit = temp2 % 10; 
            reversed2 = reversed2 * 10 + digit;
            temp2 = temp2 / 10;
        }
        if (reversed2 == num2) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}