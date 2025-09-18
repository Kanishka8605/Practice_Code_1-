import java.util.Scanner;
public class sumeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
       int sum=0;
        for (int i=1;i<=num;i+=2){
           
                sum+=i;
                
            }System.out.print(sum);

        }
    }
