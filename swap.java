import java.util.Scanner;

public class swap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.next();  
        int len = num.length();

        if (len == 1) {
           
            System.out.println(num);
        } else {
            
            char[] digits = num.toCharArray();
            char temp = digits[0];
            digits[0] = digits[len - 1];
            digits[len - 1] = temp;

            System.out.println(new String(digits));
        }

        sc.close();
    }
}
