import java.util.Scanner;

public class Year {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total days: ");
        int totalDays = sc.nextInt();

        int years = 0, months = 0;

        while (totalDays >= 365) {
            years++;
            totalDays -= 365;
        }
        while (totalDays >= 30) {
            months++;
            totalDays -= 30;
        }

        System.out.println(years + " years " + months + " months " + totalDays + " days");
    }
}
 
