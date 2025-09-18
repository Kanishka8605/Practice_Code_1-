import java.util.Scanner;
class Divis{
    public static void main(String args[]){
        Scanner abc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=abc.nextInt();
        
        if(n%3==0 && n%5==0 )
        System.out.println("Yes");
        else
        System.out.println("No");
    }
}