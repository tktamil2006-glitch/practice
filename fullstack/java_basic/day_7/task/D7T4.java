
import java.sql.*;

class BankAccount {
    private int accountId;
    private String customerName;
    private double balance;

    public BankAccount(int accountId, String customerName, double balance) {
        this.accountId = accountId;
        this.customerName = customerName;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void calculateInterest() {
        System.out.println("Interest Calculation");
    }
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, balance);
    }

    @Override
    public void calculateInterest() {
        double interest = getBalance() * 0.05;
        System.out.println("Savings Interest : " + interest);
    }
}

class CurrentAccount extends BankAccount {

    public CurrentAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, balance);
    }

    @Override
    public void calculateInterest() {
        double interest = getBalance() * 0.03;
        System.out.println("Current Interest : " + interest);
    }
}

class DBConnection {

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/day7",
                "root",
                "example-password");
    }
}

class BankAccountDAO {

    Connection con;

    public BankAccountDAO() throws Exception {
        con = DBConnection.getConnection();
    }

    public void insertAccount(BankAccount acc, String accountType) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "insert into bank_accounts values(?,?,?,?)");

        ps.setInt(1, acc.getAccountId());
        ps.setString(2, acc.getCustomerName());
        ps.setString(3, accountType);
        ps.setDouble(4, acc.getBalance());

        ps.executeUpdate();

        System.out.println("Account Inserted");

        ps.close();
    }

    public void displayAccount(int accountId) throws Exception {

        PreparedStatement ps = con.prepareStatement(
                "select * from bank_accounts where accountId=?");

        ps.setInt(1, accountId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println("Account ID : " + rs.getInt("accountId"));
            System.out.println("Customer Name : " + rs.getString("customerName"));
            System.out.println("Account Type : " + rs.getString("accountType"));
            System.out.println("Balance : " + rs.getDouble("balance"));
        }

        rs.close();
        ps.close();
    }

    public void deposit(int accountId, double amount) throws Exception {

        PreparedStatement ps1 = con.prepareStatement(
                "select balance from bank_accounts where accountId=?");

        ps1.setInt(1, accountId);

        ResultSet rs = ps1.executeQuery();

        double balance = 0;

        if (rs.next()) {
            balance = rs.getDouble("balance");
        }

        balance += amount;

        PreparedStatement ps2 = con.prepareStatement(
                "update bank_accounts set balance=? where accountId=?");

        ps2.setDouble(1, balance);
        ps2.setInt(2, accountId);

        ps2.executeUpdate();

        System.out.println("Amount Deposited");

        rs.close();
        ps1.close();
        ps2.close();
    }

    public void withdraw(int accountId, double amount) throws Exception {

        PreparedStatement ps1 = con.prepareStatement(
                "select balance from bank_accounts where accountId=?");

        ps1.setInt(1, accountId);

        ResultSet rs = ps1.executeQuery();

        double balance = 0;

        if (rs.next()) {
            balance = rs.getDouble("balance");
        }

        if (balance >= amount) {

            balance -= amount;

            PreparedStatement ps2 = con.prepareStatement(
                    "update bank_accounts set balance=? where accountId=?");

            ps2.setDouble(1, balance);
            ps2.setInt(2, accountId);

            ps2.executeUpdate();

            System.out.println("Withdrawal Successful");

            ps2.close();

        } else {
            System.out.println("Insufficient Balance");
        }

        rs.close();
        ps1.close();
    }
}

public class D7T4 {
    public static void main(String[] args) throws Exception {

        SavingsAccount s1 =
                new SavingsAccount(101, "Kishore", 50000);

        CurrentAccount c1 =
                new CurrentAccount(102, "Arjun", 30000);

        BankAccountDAO dao = new BankAccountDAO();

        dao.insertAccount(s1, "Savings");
        dao.insertAccount(c1, "Current");

        s1.calculateInterest();
        c1.calculateInterest();

        dao.displayAccount(101);

        dao.deposit(101, 5000);

        dao.withdraw(101, 2000);

        System.out.println("\nUpdated Account Details");

        dao.displayAccount(101);
    }
}
