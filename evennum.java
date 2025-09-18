import java.util.Scanner;
public class evennum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sss=sc.nextInt();
        for (int i=sss;i<=num;i++){
            if(i % 2 == 0){
                System.out.print(i+"");
            }
        }
    }
}