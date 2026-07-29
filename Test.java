import java.util.Random;
import java.util.Scanner;

class Accountholder {

    Scanner input = new Scanner(System.in);

    protected String name;
    protected int accountNumber;
    protected int pin;

    public Accountholder() {
        this.name = "";
        this.accountNumber = 0;
        this.pin = 0;
    }

    public void input() {

        System.out.print("Enter Account Number: ");
        accountNumber = input.nextInt();
        input.nextLine(); // clear buffer

        System.out.print("Enter Account Holder Name: ");
        name = input.nextLine();

        System.out.print("Enter PIN: ");
        pin = input.nextInt();
    }

    public void print() {
        System.out.println("\nAccount Holder Name : " + name);
        System.out.println("Account Number      : " + accountNumber);
    }

    public boolean password() {

        if (pin == 1972) {
            System.out.println("Correct PIN.");
            return true;
        } else {
            System.out.println("Incorrect PIN.");
            return false;
        }
    }
}

class Bank extends Accountholder {

    Scanner input = new Scanner(System.in);

    private int balance;
    private int otp;
    private String date;

    public Bank() {
        super();
        balance = 10000;      // Initial balance
        otp = 0;
        date = "";
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Balance : " + balance);
        System.out.println("Date    : " + date);
    }

    public boolean OTP() {

        Random random = new Random();

        otp = 100000 + random.nextInt(900000);

        System.out.println("Generated OTP: " + otp);

        System.out.print("Enter OTP: ");
        int userInput = input.nextInt();

        if (userInput == otp) {
            System.out.println("OTP Verified.");
            return true;
        } else {
            System.out.println("Invalid OTP.");
            return false;
        }
    }

    public void withdraw() {

        System.out.print("Enter Withdraw Amount: ");
        int amount = input.nextInt();

        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful.");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance.");
        }
    }
}

public class Test {

    public static void main(String[] args) {

        Bank b1 = new Bank();

        b1.input();

        if (b1.password()) {

            if (b1.OTP()) {

                b1.withdraw();
                b1.setDate("29/07/2026");
                b1.print();

                System.out.println("Thank you for banking with us.");
            }
        }
    }
}