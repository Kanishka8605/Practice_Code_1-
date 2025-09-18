import java.util.Scanner;
class Group{
    public static void main(String args[]){
        Scanner abc=new Scanner(System.in);
        System.out.println("Enter the age:");
        
        int age=abc.nextInt();
        System.out.println("Enter the Gender:");
        int gen=abc.nextInt();
        if( gen==1){
            if(age<25){
                System.out.println("Group-1");
            }
        else if(age>=25 && age<45){
            System.out.println("Group-3");
            }
            else{
            System.out.println("Group-5");
            }
        }
        else if(gen==2){
            if(age<25){
                System.out.println("Group-2");
            }
            else if(age>=age && age<45){
                System.out.println("Group-4");
            }
            else{
                System.out.println("Group-5");
            }}
    
        else{
            System.out.println("Invalid");
    }}}

