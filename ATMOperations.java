public class ATMOperations extends Account { //inheritence
    //My child class

    public ATMOperations(String name, String email, int pin, double balance) { //this is constructor
        super(name, email, pin, balance); //super() menas parent class constructor call
    }

    public void deposit(double amt) {
        if (amt > 0) {
            balance = balance + amt;
            System.out.println("Deposited: " + amt + " BDT");
            saveTransaction("Deposited: " + amt);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amt) {
        if (amt <= 0) {
            System.out.println("Invalid withdraw amount!");
        } else if (amt > balance) {
            System.out.println("Not enough balance!");
        } else {
            balance = balance - amt;
            System.out.println("Withdrawn: " + amt + " BDT");
            saveTransaction("Withdrawn: " + amt);
        }
    }

    public void checkBalance() {
        System.out.println("Your balance: " + balance + " BDT");
    }
}
