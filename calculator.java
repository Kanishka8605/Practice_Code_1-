import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double begin = sc.nextDouble();
        double end = sc.nextDouble();
        double distance = end - begin;
        double remuneration = distance * 25;
        System.out.printf("%.2f %.2f\n", distance, remuneration);
    }
}
