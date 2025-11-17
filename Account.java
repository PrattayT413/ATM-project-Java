import java.io.FileWriter; //work file write
import java.io.IOException; //find worng

public class Account { //Parent class....
    protected String name;
    protected String email;
    protected int pin;
    protected double balance; //those method can use parent and child class also

    public Account(String name, String email, int pin, double balance) { //those methods are constructor
        this.name = name;
        this.email = email;
        this.pin = pin;
        this.balance = balance;//this means your own variable
    }

    public boolean verifyEmail() { //this method verify email
        if (email.contains("@") && email.contains(".")) {
            return true;
        } else {
            return false;
        }
    }

    public boolean checkPin(int enteredPin) { //cheaked user pin 
        if (pin == enteredPin) {
            return true;
        } else {
            return false;
        }
    }

    public void saveTransaction(String msg) {
        try {
            FileWriter fw = new FileWriter("transactions.txt", true);//fw is object of FileWriter
            //FileWriter use for write data or save data
            fw.write(msg + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }
}
