import javax.swing.*; //GUi library pakage .
import java.awt.*; //layout ,color, front size ,position 
import java.awt.event.*; // GUI button,mouse move, keyboard press 
import java.io.*; // file handling..
import java.util.ArrayList;//save transaction history
import java.util.HashMap;// verification user with email
import java.util.regex.Pattern;// patern match for email format

// User class to store user data and transaction history
class User implements Serializable {
    private String name;
    private String email;
    private int pin;
    private double balance;
    private ArrayList<String> transactions;

    public User(String name, String email, int pin, double balance) {
        this.name = name;
        this.email = email;
        this.pin = pin;
        this.balance = balance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with balance: " + balance);
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getPin() { return pin; }
    public double getBalance() { return balance; }
    public ArrayList<String> getTransactions() { return transactions; }

    public void deposit(double amount) {
        balance += amount;
        transactions.add("Deposited: " + amount + " | New Balance: " + balance);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        transactions.add("Withdrawn: " + amount + " | New Balance: " + balance);
        return true;
    }

    public boolean verifyEmail() {
        String regex = "^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
        return Pattern.matches(regex, email);
    }
}

// Main GUI class
public class ATMGUIScreen extends JFrame {

    private HashMap<String, User> users;
    private final String FILE_NAME = "users.dat";

    public ATMGUIScreen() {
        loadUsers();
        showRegistrationScreen();
    }

    // Load users from file
    private void loadUsers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            users = (HashMap<String, User>) ois.readObject();
        } catch (Exception e) {
            users = new HashMap<>();
        }
    }

    // Save users to file
    private void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(users);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving user data!");
        }
    }

    // Registration Screen
    private void showRegistrationScreen() {
        getContentPane().removeAll();
        setTitle("ATM Registration");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10));

        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField pinField = new JPasswordField();
        JButton registerBtn = new JButton("Register");

        add(new JLabel("Name:"));
        add(nameField);
        add(new JLabel("Email:"));
        add(emailField);
        add(new JLabel("PIN:"));
        add(pinField);
        add(new JLabel(""));
        add(registerBtn);

        registerBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String pinText = new String(pinField.getPassword()).trim();

            try {
                int pin = Integer.parseInt(pinText);
                if (users.containsKey(email)) {
                    JOptionPane.showMessageDialog(this, "User already exists!");
                    return;
                }

                User user = new User(name, email, pin, 100000);
                if (!user.verifyEmail()) {
                    JOptionPane.showMessageDialog(this, "Invalid email format!");
                    return;
                }

                users.put(email, user);
                saveUsers();
                JOptionPane.showMessageDialog(this, "Registration successful!");
                showLoginScreen();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "PIN must be a number!");
            }
        });

        setVisible(true);
    }

    // Login Screen
    private void showLoginScreen() {
        getContentPane().removeAll();
        setTitle("ATM Login");
        setSize(400, 200);
        setLayout(new GridLayout(3, 2, 10, 10));

        JTextField emailField = new JTextField();
        JPasswordField pinField = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        add(new JLabel("Email:"));
        add(emailField);
        add(new JLabel("PIN:"));
        add(pinField);
        add(new JLabel(""));
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            String email = emailField.getText().trim();
            String pinText = new String(pinField.getPassword()).trim();
            try {
                int pin = Integer.parseInt(pinText);
                User user = users.get(email);

                if (user != null && user.getPin() == pin) {
                    showATMMenu(user);
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid email or PIN!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "PIN must be a number!");
            }
        });

        setVisible(true);
    }

    // ATM Menu
    private void showATMMenu(User user) {
        getContentPane().removeAll();
        setTitle("Welcome, " + user.getName());
        setSize(400, 350);
        setLayout(new GridLayout(5, 1, 10, 10));

        JButton balanceBtn = new JButton("Check Balance");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton historyBtn = new JButton("Transaction History");
        JButton logoutBtn = new JButton("Logout");

        add(balanceBtn);
        add(depositBtn);
        add(withdrawBtn);
        add(historyBtn);
        add(logoutBtn);

        // Check balance
        balanceBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Current Balance: " + user.getBalance()));

        // Deposit
        depositBtn.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog("Enter deposit amount:");
            try {
                double amount = Double.parseDouble(amountStr);
                if (amount <= 0) throw new NumberFormatException();
                user.deposit(amount);
                saveUsers();
                JOptionPane.showMessageDialog(this, "Deposit successful! New Balance: " + user.getBalance());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!");
            }
        });

        // Withdraw
        withdrawBtn.addActionListener(e -> {
            String amountStr = JOptionPane.showInputDialog("Enter withdraw amount:");
            try {
                double amount = Double.parseDouble(amountStr);
                if (amount <= 0) throw new NumberFormatException();
                if (user.withdraw(amount)) {
                    saveUsers();
                    JOptionPane.showMessageDialog(this, "Withdraw successful! New Balance: " + user.getBalance());
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient balance!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!");
            }
        });

        // Transaction history
        historyBtn.addActionListener(e -> {
            ArrayList<String> tx = user.getTransactions();
            StringBuilder sb = new StringBuilder();
            for (String t : tx) sb.append(t).append("\n");
            JOptionPane.showMessageDialog(this, sb.toString(), "Transaction History", JOptionPane.INFORMATION_MESSAGE);
        });

        // Logout
        logoutBtn.addActionListener(e -> showLoginScreen());

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ATMGUIScreen::new);
    }
}
