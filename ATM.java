import java.util.Scanner;

public class ATM {
    static double balance = 1000;       //initial balance

    public static void checkBalance(){
        System.out.println("Your Balance: "+balance);
    }
    public static void deposit(double amount){
        balance = balance + amount;
        System.out.println("Amount Deposited Successfully");
    }
    public static void withdraw(double amount){
        if (amount > balance){
            System.out.println("Insufficient Baalance");
        } else {
                 balance =  balance - amount;
                 System.out.println("Please collect your cash");
          }
    }



 public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
    int choice;

    do {
        System.out.println("\n--- ATM MENU ---");
        System.out.println("1.Check Balance");
        System.out.println("2.Deposit");
        System.out.println("3.Withdraw");
        System.out.println("Exit");

        System.out.println("Enter choice: ");
        choice = sc.nextInt();

        switch(choice){
            case 1:
                checkBalance();
                break;

            case 2:
                System.out.println("Enter amount to deposit: ");
                double depositAmount = sc.nextDouble();
                deposit(depositAmount);
                break;
                
            case 3:
                System.out.println("Enter amount to withdraw: ");
                double withdrawAmount = sc.nextDouble();
                withdraw(withdrawAmount);
                break;
                
            case 4:
                System.out.println("Thank you for using ATM");
                break;
                
            default:
                System.out.println("Invalid Choice");    
        }
    }while(choice != 4);
    sc.close();
 }
}