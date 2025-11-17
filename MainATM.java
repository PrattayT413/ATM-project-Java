import java.util.Scanner;

public class MainATM { //Main class
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);//Scanner sc use for inputs from user

        System.out.println("====== JAVA ATM SYSTEM ======"); //User name,email,PIN,balance:100000
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Set a new PIN: ");
        int pin = sc.nextInt();

        ATMOperations atm = new ATMOperations(name, email, pin, 100000);//ATMOperations is class name (blueprint)
        //atm is object
        //constructor data

        if (!atm.verifyEmail()) { //verify email;
            //if input worng email the program cancel;
            System.out.println("Invalid email format!");
            sc.close();
            return;
        }

        System.out.println("Registration successful!");//user login 
        System.out.print("Enter your PIN to login: ");
        int checkPin = sc.nextInt();

        if (!atm.checkPin(checkPin)) {
            System.out.println("Wrong PIN!");//if PIN doesn't match showing ""Worng PIN"" then program break;
            sc.close();
            return;
        }

        int choice = 0;
        do {
            System.out.println("\n--- ATM MENU ---");//Showing menu of ATM (balance,deposit,withdraw,exit);//choice is variable
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                atm.checkBalance();
            } else if (choice == 2) {
                System.out.print("Enter deposit amount: ");
                double dep = sc.nextDouble();
                atm.deposit(dep);
            } else if (choice == 3) {
                System.out.print("Enter withdraw amount: ");
                double wd = sc.nextDouble();
                atm.withdraw(wd);
            } else if (choice == 4) {
                System.out.println("Thank you for using ATM!");
            } else {
                System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
