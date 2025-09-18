import java.util.Scanner;

public class sbicard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int primaryAge = sc.nextInt();   
        int addOnAge  = sc.nextInt(); 
        int empType   = sc.nextInt();  
        int income    = sc.nextInt();   

        boolean primaryAgeOk = (primaryAge >= 21 && primaryAge <= 60);
        boolean addOnOk     = (addOnAge > 18); 
        boolean empTypeOk   = (empType >= 1 && empType <= 4);
        boolean incomeOk    = (income <= 300000 && income >= 0);

        if (primaryAgeOk && addOnOk && empTypeOk && incomeOk) {
            System.out.println("Yes. You are eligible for SBI credit cards");
        } else {
            System.out.println("No. You are not eligible for SBI credit cards");
        }
    }
}


